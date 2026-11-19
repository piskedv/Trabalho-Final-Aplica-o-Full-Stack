-- =========================================================
--  Catálogo de Filmes
--  Tabelas: Genero, Usuario, Produtora, Filme, Avaliacao
--  (nomes de tabelas em minúsculas para funcionar em Linux, Mac e Windows)
-- =========================================================
DROP DATABASE IF EXISTS catalogo_filmes;
CREATE DATABASE catalogo_filmes CHARACTER SET utf8mb4;
USE catalogo_filmes;

CREATE TABLE genero (
    Id_Genero INT AUTO_INCREMENT PRIMARY KEY,
    Nome_Genero VARCHAR(100) NOT NULL
);

CREATE TABLE usuario (
    Id_Usuario INT AUTO_INCREMENT PRIMARY KEY,
    Telefone_Usuario VARCHAR(20),
    Nome_Usuario VARCHAR(100) NOT NULL
);

CREATE TABLE produtora (
    Id_Produtora INT AUTO_INCREMENT PRIMARY KEY,
    Nome_Produtora VARCHAR(100) NOT NULL,
    Pais_Produtora VARCHAR(100)
);

CREATE TABLE filme (
    Id_Filme INT AUTO_INCREMENT PRIMARY KEY,
    ano_Lancamento INT,
    Titulo VARCHAR(150) NOT NULL,
    Duracao INT,
    Classificacao VARCHAR(30),
    Id_Genero INT,
    Id_Produtora INT,
    FOREIGN KEY (Id_Genero) REFERENCES genero(Id_Genero),
    FOREIGN KEY (Id_Produtora) REFERENCES produtora(Id_Produtora)
);

CREATE TABLE avaliacao (
    Id_Avaliacao INT AUTO_INCREMENT PRIMARY KEY,
    Critica_Avaliacao TEXT,
    Id_Filme INT NOT NULL,
    Id_Usuario INT NOT NULL,
    Nota_Avaliacao DECIMAL(3,1),
    FOREIGN KEY (Id_Filme) REFERENCES filme(Id_Filme),
    FOREIGN KEY (Id_Usuario) REFERENCES usuario(Id_Usuario)
);

-- ---------------------------- Dados ----------------------------
INSERT INTO genero (Nome_Genero) VALUES
 ('Ficção Científica'),('Drama'),('Comédia'),('Terror'),('Animação');

INSERT INTO produtora (Nome_Produtora, Pais_Produtora) VALUES
 ('Warner Bros.','EUA'),('Barunson E&A','Coreia do Sul'),('O2 Filmes','Brasil'),
 ('Studio Ghibli','Japão'),('Universal Pictures','EUA');

INSERT INTO usuario (Telefone_Usuario, Nome_Usuario) VALUES
 ('(47) 99999-0001','Ana Souza'),('(47) 99999-0002','Bruno Lima'),
 ('(47) 99999-0003','Carla Mendes'),('(47) 99999-0004','Diego Alves');

INSERT INTO filme (ano_Lancamento, Titulo, Duracao, Classificacao, Id_Genero, Id_Produtora) VALUES
 (2010,'A Origem',148,'14 anos',1,1),
 (2014,'Interestelar',169,'10 anos',1,1),
 (2019,'Parasita',132,'16 anos',2,2),
 (2002,'Cidade de Deus',130,'18 anos',2,3),
 (2001,'A Viagem de Chihiro',125,'Livre',5,4),
 (2023,'Barbie',114,'12 anos',3,1);

INSERT INTO avaliacao (Critica_Avaliacao, Id_Filme, Id_Usuario, Nota_Avaliacao) VALUES
 ('Roteiro genial e cheio de camadas.',1,1,9.5),
 ('Trilha sonora incrível.',1,2,9.0),
 ('Emocionante do começo ao fim.',2,3,9.2),
 ('Crítica social afiada.',3,1,9.8),
 ('Cru e impactante.',4,2,9.0),
 ('Obra-prima da animação.',5,4,10.0),
 ('Divertido e colorido.',6,3,7.5),
 ('Esperava mais.',6,4,6.5);

-- View do catálogo (une todas as tabelas)
CREATE VIEW Catalogo_de_Filmes AS
SELECT F.Titulo, F.ano_Lancamento AS Ano, A.Nota_Avaliacao AS Avaliacao, F.Duracao,
       G.Nome_Genero AS Genero, U.Nome_Usuario AS Usuario, P.Nome_Produtora AS Produtora,
       F.Classificacao
FROM filme F
INNER JOIN genero G ON F.Id_Genero = G.Id_Genero
INNER JOIN produtora P ON F.Id_Produtora = P.Id_Produtora
LEFT JOIN avaliacao A ON F.Id_Filme = A.Id_Filme
LEFT JOIN usuario U ON A.Id_Usuario = U.Id_Usuario;


SELECT * FROM Catalogo_de_Filmes;