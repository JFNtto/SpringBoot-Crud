# 🛒 CRUD de Produtos - Spring Boot + PostgreSQL

Este projeto é um exemplo simples de aplicação **CRUD** desenvolvido em **Spring Boot**, utilizando **PostgreSQL** como banco de dados.  
O objetivo é gerenciar os produtos de um mercado, permitindo operações básicas de cadastro, consulta, atualização e exclusão.

---

## 🚀 Tecnologias utilizadas
- Java 17+
- Spring Boot (Web, Data JPA)
- PostgreSQL
- Maven
- Hibernate
- Postman (para testes de API)

---

## 📦 Estrutura do projeto
- `model` → Entidades (ex: `Produto`)
- `repository` → Interfaces de acesso ao banco (Spring Data JPA)
- `controller` → Endpoints REST
- `service` → Regras de negócio

---

## 🗄️ Configuração do banco de dados
No arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mercado
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

---

## Complemento
Este foi **o meu primeiro projeto desenvolvido utilizando Spring Boot**  
e também **o meu primeiro projeto publicado diretamente do Linux**.
