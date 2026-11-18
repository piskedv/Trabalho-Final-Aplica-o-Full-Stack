# Catálogo de Filmes

Projeto organizado no estilo do `simulado_gabarito`, mantendo as tabelas do catálogo (Genero, Usuario, Produtora, Filme e Avaliacao).

## 1. Banco de dados
1. Abra o MySQL Workbench.
2. Execute `database/schema.sql`.
3. O script cria o banco `catalogo_filmes` e insere dados de exemplo.
4. Atenção: o script começa com `DROP DATABASE IF EXISTS`, então apaga um banco anterior com esse mesmo nome.

## 2. Configurar o back-end
Abra `backend/src/main/resources/application.properties` e informe seu usuário e senha do MySQL:

```properties
spring.application.name=demo
spring.datasource.url=jdbc:mysql://localhost:3306/catalogo_filmes
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

A linha da senha deve usar `spring.datasource.password=`, por exemplo:
`spring.datasource.password=1234`

## 3. Executar
No terminal, entre na pasta `backend` e execute no Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

O back-end ficará disponível em `http://localhost:8080`.

## 4. Abrir o front-end
Abra `frontend/index.html` no navegador. O JavaScript faz requisições para `http://localhost:8080`.

## 5. Endpoints principais

| Método | URL | Função |
|---|---|---|
| GET | `/filmes` | Lista filmes |
| GET | `/filmes/genero?id=1` | Busca filmes por gênero |
| GET | `/filmes/titulo?texto=ori` | Busca por parte do título |
| POST | `/filmes` | Cadastra filme |
| PUT | `/filmes/{id}` | Edita filme |
| DELETE | `/filmes/{id}` | Exclui filme e avaliações |
| GET | `/avaliacoes` | Lista todas as avaliações |
| GET | `/avaliacoes?filmeId=1` | Lista avaliações de um filme |
| POST | `/avaliacoes` | Cadastra avaliação |
| GET | `/generos` | Lista gêneros |
| GET | `/produtoras` | Lista produtoras |
| GET | `/usuarios` | Lista usuários |

## 6. JSON de exemplo

Cadastro de filme:

```json
{
  "titulo": "Meu filme",
  "anoLancamento": 2025,
  "duracao": 120,
  "classificacao": "12 anos",
  "genero": { "id": 1 },
  "produtora": { "id": 1 }
}
```

Cadastro de avaliação:

```json
{
  "nota": 9.5,
  "critica": "Gostei muito do filme.",
  "filme": { "id": 1 },
  "usuario": { "id": 1 }
}
```
