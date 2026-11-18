const API = "http://localhost:8080";
const $ = id => document.getElementById(id);
let editandoId = null;
let medias = {};   // id do filme -> nota média

function mostrar(texto, tipo) {
  const m = $("mensagem");
  m.textContent = texto;
  m.className = "mensagem " + tipo;
  setTimeout(() => m.classList.add("oculto"), 5000);
}

async function chamar(caminho, opcoes) {
  const resp = await fetch(API + caminho, opcoes);
  const dados = await resp.json().catch(() => ({}));
  if (!resp.ok) throw new Error(dados.erro || "Erro " + resp.status);
  return dados;
}

function preencher(id, itens, campoNome, padrao) {
  $(id).innerHTML = `<option value="">${padrao}</option>` +
    itens.map(i => `<option value="${i.id}">${i[campoNome]}</option>`).join("");
}

async function carregarOpcoes() {
  try {
    const [g, p, u, f] = await Promise.all([
      chamar("/generos"), chamar("/produtoras"), chamar("/usuarios"), chamar("/filmes")]);
    preencher("generoId", g, "nomeGenero", "Selecione...");
    preencher("filtroGenero", g, "nomeGenero", "Escolha um gênero");
    preencher("produtoraId", p, "nomeProdutora", "Selecione...");
    preencher("avUsuario", u, "nomeUsuario", "Selecione...");
    preencher("avFilme", f, "titulo", "Selecione...");
    preencher("verAvFilme", f, "titulo", "Escolha um filme");
  } catch (err) { mostrar(err.message, "erro"); }
}

async function calcularMedias() {
  const todas = await chamar("/avaliacoes");
  const soma = {};
  todas.forEach(a => {
    soma[a.filme.id] = soma[a.filme.id] || { s: 0, n: 0 };
    soma[a.filme.id].s += a.nota;
    soma[a.filme.id].n++;
  });
  medias = {};
  Object.entries(soma).forEach(([id, v]) => medias[id] = (v.s / v.n).toFixed(1));
}

function renderizar(filmes) {
  if (!filmes.length) {
    $("lista").innerHTML = `<tr><td colspan="9">Nenhum filme encontrado.</td></tr>`;
    return;
  }
  $("lista").innerHTML = filmes.map(f => `
    <tr>
      <td>${f.id}</td><td>${f.titulo}</td><td>${f.anoLancamento}</td><td>${f.duracao} min</td>
      <td>${f.classificacao ?? "-"}</td>
      <td>${f.genero.nomeGenero}</td>
      <td>${f.produtora.nomeProdutora} (${f.produtora.paisProdutora ?? "-"})</td>
      <td>${medias[f.id] ?? "sem notas"}</td>
      <td>
        <button onclick='editar(${JSON.stringify(f)})'>Editar</button>
        <button class="perigo" onclick="apagar(${f.id})">Excluir</button>
      </td>
    </tr>`).join("");
}

async function listarTodos() {
  try {
    await calcularMedias();
    renderizar(await chamar("/filmes"));
  } catch (err) { mostrar(err.message, "erro"); }
}

$("btnTodos").onclick = listarTodos;

$("btnGenero").onclick = async () => {
  const id = $("filtroGenero").value;
  if (!id) return mostrar("Escolha um gênero para buscar.", "erro");
  try {
    const r = await chamar("/filmes/genero?id=" + id);
    renderizar(r);
    mostrar(r.length + " filme(s) encontrado(s).", "sucesso");
  } catch (err) { mostrar(err.message, "erro"); }
};

$("btnTitulo").onclick = async () => {
  const t = $("filtroTitulo").value.trim();
  if (!t) return mostrar("Digite parte do título.", "erro");
  try {
    const r = await chamar("/filmes/titulo?texto=" + encodeURIComponent(t));
    renderizar(r);
    mostrar(r.length + " filme(s) encontrado(s).", "sucesso");
  } catch (err) { mostrar(err.message, "erro"); }
};

$("formFilme").onsubmit = async ev => {
  ev.preventDefault();
  const corpo = {
    titulo: $("titulo").value,
    anoLancamento: Number($("ano").value),
    duracao: Number($("duracao").value),
    classificacao: $("classificacao").value,
    generoId: Number($("generoId").value) || null,
    produtoraId: Number($("produtoraId").value) || null
  };
  try {
    await chamar(editandoId ? "/filmes/" + editandoId : "/filmes", {
      method: editandoId ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(corpo)
    });
    mostrar(editandoId ? "Filme atualizado com sucesso!" : "Filme cadastrado com sucesso!", "sucesso");
    cancelarEdicao();
    await carregarOpcoes();
    listarTodos();
  } catch (err) { mostrar(err.message, "erro"); }
};

function editar(f) {
  editandoId = f.id;
  $("titulo").value = f.titulo;
  $("ano").value = f.anoLancamento;
  $("duracao").value = f.duracao;
  $("classificacao").value = f.classificacao;
  $("generoId").value = f.genero.id;
  $("produtoraId").value = f.produtora.id;
  $("tituloForm").textContent = "Editar filme #" + f.id;
  $("btnSalvar").textContent = "Salvar alterações";
  $("btnCancelar").classList.remove("oculto");
  window.scrollTo({ top: 0, behavior: "smooth" });
}

function cancelarEdicao() {
  editandoId = null;
  $("formFilme").reset();
  $("tituloForm").textContent = "Cadastrar filme";
  $("btnSalvar").textContent = "Cadastrar";
  $("btnCancelar").classList.add("oculto");
}
$("btnCancelar").onclick = cancelarEdicao;

async function apagar(id) {
  if (!confirm("Excluir o filme #" + id + " e suas avaliações?")) return;
  try {
    const r = await chamar("/filmes/" + id, { method: "DELETE" });
    mostrar(r.mensagem, "sucesso");
    await carregarOpcoes();
    listarTodos();
  } catch (err) { mostrar(err.message, "erro"); }
}

// ---------------- Avaliações ----------------
function renderizarAv(lista) {
  $("listaAv").innerHTML = lista.length ? lista.map(a => `
    <tr><td>${a.filme.titulo}</td><td>${a.usuario.nomeUsuario}</td>
        <td>${a.nota}</td><td>${a.critica ?? "-"}</td></tr>`).join("")
    : `<tr><td colspan="4">Nenhuma avaliação encontrada.</td></tr>`;
}

$("btnVerAv").onclick = async () => {
  const id = $("verAvFilme").value;
  if (!id) return mostrar("Escolha um filme.", "erro");
  try { renderizarAv(await chamar("/avaliacoes?filmeId=" + id)); }
  catch (err) { mostrar(err.message, "erro"); }
};

$("formAvaliacao").onsubmit = async ev => {
  ev.preventDefault();
  try {
    await chamar("/avaliacoes", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        filmeId: Number($("avFilme").value) || null,
        usuarioId: Number($("avUsuario").value) || null,
        nota: Number($("avNota").value),
        critica: $("avCritica").value
      })
    });
    mostrar("Avaliação cadastrada com sucesso!", "sucesso");
    $("formAvaliacao").reset();
    listarTodos();
  } catch (err) { mostrar(err.message, "erro"); }
};

carregarOpcoes();
listarTodos();
