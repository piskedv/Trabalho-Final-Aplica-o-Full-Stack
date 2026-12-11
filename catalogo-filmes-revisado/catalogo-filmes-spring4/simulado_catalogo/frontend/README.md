# Lumière: front-end

Front-end em HTML, CSS e JavaScript puro (sem framework e sem build), ligado ao backend Spring Boot do catálogo.

## Páginas

- `index.html`: busca por título, destaque (filme com maior média), carrossel "Em alta", catálogo com filtro por gênero.
- `filme.html?id=1`: detalhes do filme, média das avaliações, críticas e formulário para avaliar, além de "Você também pode gostar".
- `gerenciar.html`: cadastrar, editar e excluir filmes (link no rodapé).

## Como rodar

1. Crie o banco com `database/schema.sql` e suba o backend (`./mvnw spring-boot:run` na pasta `backend`). Ele sobe na porta 8080.
2. Abra o `index.html` no navegador, ou sirva a pasta: `npx serve .` / `python -m http.server 5500` / Live Server do VS Code.

Se o backend estiver em outro endereço, troque `API_URL` no começo de `js/api.js`.

## Rotas usadas

| Tela        | Rota                                                        |
|-------------|-------------------------------------------------------------|
| Catálogo    | `GET /filmes`, `GET /filmes/genero?id=`, `GET /filmes/titulo?texto=` |
| Notas       | `GET /avaliacoes` (média calculada no front, nota de 0 a 10 vira 5 estrelas) |
| Filme       | `GET /avaliacoes?filmeId=`, `POST /avaliacoes`, `GET /apoio/usuarios` |
| Gerenciar   | `POST /filmes`, `PUT /filmes/{id}`, `DELETE /filmes/{id}`, `GET /apoio/generos`, `GET /apoio/produtoras` |

Como não existe `GET /filmes/{id}`, a página do filme busca a lista e encontra o filme pelo id.
O banco não guarda imagens, então as capas são geradas a partir do título.
O campo "Sinopse" já está na tela; se for criada a coluna `sinopse` no `Filme`, ela aparece sozinha.
O logo (`img/logo.png`) foi recortado do protótipo; se tiver o arquivo original em melhor resolução, é só substituir.

## Estrutura

```
index.html  filme.html  gerenciar.html
css/style.css
js/api.js        -> URL da API e todas as chamadas ao backend
js/comum.js      -> cards, capas, estrelas, avisos
js/home.js       -> página inicial, carrossel, filtro e busca
js/filme.js      -> detalhes, críticas e avaliação
js/gerenciar.js  -> cadastro, edição e exclusão
```
