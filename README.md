# webserver-JAVA

## API REST - Biblioteca

Projeto desenvolvido em Spring Boot para gerenciamento de autores e livros, com arquitetura em camadas:

- `entities`
- `repositories`
- `services`
- `resources`

## Tecnologias

- Java 17
- Spring Boot 3.3.0
- Maven
- PostgreSQL

## Configuracao do banco

O arquivo `src/main/resources/application.properties` esta configurado com:

- banco: `biblioteca`
- usuario: `postgres`
- senha: `postgres`

Antes de executar, crie o banco PostgreSQL:

```sql
CREATE DATABASE biblioteca;
```

Se necessario, ajuste usuario e senha no `application.properties`.

## Como executar

```bash
mvn spring-boot:run
```

API base:

```text
http://localhost:8080
```

## Testes

```bash
mvn test
```
