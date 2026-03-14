# 🛒 CRUD de Produtos — Spring Boot

API REST para gerenciamento de produtos, desenvolvida com Java e Spring Boot.

## 🚀 Tecnologias

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring Validation
- PostgreSQL
- Lombok

## 📋 Funcionalidades

- ✅ Cadastrar produto
- ✅ Listar todos os produtos
- ✅ Buscar produto por ID
- ✅ Atualizar produto
- ✅ Deletar produto

## 🏗️ Arquitetura

```
Controller → Service → Repository → Banco de Dados
```

O projeto segue o padrão de camadas:

- **Model** — entidade `Produto` mapeada com JPA
- **Repository** — interface que estende `JpaRepository`
- **Service** — regras de negócio
- **Controller** — endpoints HTTP REST

## ⚙️ Como rodar o projeto

### Pré-requisitos

- Java 17+
- Maven
- PostgreSQL

### Configuração do banco

Crie o banco de dados no PostgreSQL:

```sql
CREATE DATABASE mercado_sa;
```

### Configuração do `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mercado_sa
spring.datasource.username=postgres
spring.datasource.password=sua_senha

spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Rodando a aplicação

```bash
./mvnw spring-boot:run
```

A API ficará disponível em: `http://localhost:8080`

## 📡 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca produto por ID |
| `POST` | `/produtos` | Cadastra novo produto |
| `PUT` | `/produtos/{id}` | Atualiza produto |
| `DELETE` | `/produtos/{id}` | Remove produto |

## 📦 Exemplo de requisição

### Criar produto (POST /produtos)

```json
{
  "nome": "Notebook",
  "descricao": "Notebook 16GB RAM",
  "preco": 3500.00
}
```

### Resposta

```json
{
  "id": 1,
  "nome": "Notebook",
  "descricao": "Notebook 16GB RAM",
  "preco": 3500.00
}
```

## 📁 Estrutura do projeto

```
src/main/java/com/example/crud_produtos/
├── CrudProdutosApplication.java
├── controller/
│   └── ProdutoController.java
├── model/
│   └── Produto.java
├── repository/
│   └── ProdutoRepository.java
└── service/
    └── ProdutoService.java
```

## 👨‍💻 Autor

Desenvolvido como projeto de estudos de Java com Spring Boot.

---

> Projeto desenvolvido para praticar os conceitos de API REST, JPA, arquitetura em camadas e boas práticas com Spring Boot.