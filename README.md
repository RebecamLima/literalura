# 📚 LiterAlura - Catálogo e Buscador de Livros

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?style=flat-square&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=flat-square&logo=postgresql)

> Desafio de desenvolvimento Java/Spring Boot do programa **Oracle Next Education (ONE)** em parceria com a **Alura**.

---

## 💻 Sobre o Projeto

O **LiterAlura** é uma aplicação de linha de comando (CLI) que consome a API pública **[Gutendex](https://gutendex.com/)** para buscar informações sobre livros e autores clássicos. Os dados buscados são processados, convertidos e persistidos em um banco de dados relacional **PostgreSQL**.

---

## 🔨 Funcionalidades

- 🔍 **Buscar livro pelo título:** Realiza requisição HTTP à API Gutendex, converte o JSON retornado e salva o livro e seu autor no banco de dados.
- 📚 **Listar livros registrados:** Exibe todos os livros salvos no banco de dados local.
- 👤 **Listar autores registrados:** Lista todos os autores cadastrados e os livros associados a eles.
- 🗓️ **Listar autores vivos em determinado ano:** Filtra os autores do banco de dados que estavam vivos no ano informado pelo usuário.
- 🌐 **Listar livros em determinado idioma:** Permite filtrar os livros cadastrados por idioma (`es`, `en`, `fr`, `pt`).

---

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3**
- **Spring Data JPA & Hibernate**
- **PostgreSQL**
- **Jackson** (Mapeamento JSON)
- **Maven** (Gerenciamento de dependências)

---

## ⚙️ Como Executar o Projeto

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/RebecamLima/literatura.git](https://github.com/sRebecamLima/literatura.git)