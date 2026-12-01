# atividade_pratica_desenvolvimento_web

# Baozi Store — API REST

API REST desenvolvida em Java com Spring Boot para a atividade prática da disciplina de **Desenvolvimento Web Back-End** (UNINTER). O sistema informatiza o controle básico de **clientes**, **produtos** e **pedidos** da loja de pães chineses **Baozi Store**.

## Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Jakarta Bean Validation
- Banco de Dados Relacional (MySQL, MariaDB ou H2)
- Postman (testes de requisição)

## Estrutura do Projeto

O projeto segue o padrão MVC do Spring, organizado sob o pacote `br.com.brainer`:

```text
src/main/java/br/com/brainer/
├── controller/   # Endpoints REST (ClienteController, ProdutoController, PedidoController)
├── model/        # Entidades JPA (Cliente, Produto, Pedido)
└── repository/   # Interfaces Spring Data JPA