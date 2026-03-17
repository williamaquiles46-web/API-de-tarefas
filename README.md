# 🚀 Projeto To-Do List com Spring Boot

Este projeto é uma API REST desenvolvida como parte dos meus estudos em **Sistemas de Informação na UFS**. O objetivo é gerenciar uma lista de tarefas (CRUD).

## 🛠️ Tecnologias Utilizadas
* **Java 17+**
* **Spring Boot 3**
* **Spring Data JPA**
* **H2 Database** (Banco de dados em memória)
* **Maven** (Gerenciador de dependências)

## 📌 Funcionalidades
- [x] Listar todas as tarefas (`GET /tarefas`)
- [x] Criar uma nova tarefa (`POST /tarefas`)
- [x] Deletar uma tarefa por ID (`DELETE /tarefas/{id}`)

## 🚀 Como rodar o projeto
1. Clone o repositório.
2. Abra no IntelliJ IDEA.
3. Certifique-se de que o Maven baixou as dependências.
4. Execute a classe `TodolistApplication`.
5. Acesse `http://localhost:8080/tarefas` no seu navegador.
