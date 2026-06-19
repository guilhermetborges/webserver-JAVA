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

## Estrutura do projeto

```text
br.edu.suainstituicao.biblioteca
 ├── entities
 │   ├── Autor.java
 │   └── Livro.java
 ├── repositories
 │   ├── AutorRepository.java
 │   └── LivroRepository.java
 ├── services
 │   ├── AutorService.java
 │   ├── LivroService.java
 │   └── exceptions
 │       ├── DatabaseException.java
 │       └── ResourceNotFoundException.java
 └── resources
     ├── AutorResource.java
     ├── LivroResource.java
     └── exceptions
```

## Requisitos atendidos

- Relacionamento `1:N` entre `Autor` e `Livro`
- `Livro` com `isbn` unico
- Validacao de `numeroPaginas > 0`
- Validacao de `anoPublicacao <= ano atual`
- Endpoint personalizado `GET /livros/autor/{autorId}`
- Uso correto de `200`, `201`, `204`, `400` e `404`
- Tratamento global de excecoes
- Build com Maven
- Banco principal em PostgreSQL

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

Configuracao padrao usada no projeto:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/biblioteca
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver
```

## Como executar com PostgreSQL

1. Inicie o PostgreSQL.
2. Crie o banco `biblioteca`.
3. Verifique usuario e senha no `application.properties`.
4. Execute:

```bash
mvn spring-boot:run
```

## Perfil alternativo para desenvolvimento local

Se voce quiser rodar sem PostgreSQL, existe um perfil `dev` com H2 em memoria:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Esse perfil e apenas auxiliar. O banco principal da entrega continua sendo PostgreSQL.

## Base da API

```text
http://localhost:8080
```

## Endpoints obrigatorios

### Autor

- `GET /autores`
- `GET /autores/{id}`
- `POST /autores`
- `PUT /autores/{id}`
- `DELETE /autores/{id}`

### Livro

- `GET /livros`
- `GET /livros/{id}`
- `POST /livros`
- `PUT /livros/{id}`
- `DELETE /livros/{id}`
- `GET /livros/autor/{autorId}`

## Exemplos de JSON

### Criar autor

```json
{
  "nome": "Machado de Assis",
  "nacionalidade": "Brasileira",
  "dataNascimento": "1839-06-21"
}
```

### Atualizar autor

```json
{
  "nome": "Machado de Assis Atualizado",
  "nacionalidade": "Brasileira",
  "dataNascimento": "1839-06-21"
}
```

### Criar livro

```json
{
  "titulo": "Dom Casmurro",
  "isbn": "9788535914849",
  "anoPublicacao": 1899,
  "numeroPaginas": 256,
  "autor": {
    "id": 1
  }
}
```

### Atualizar livro

```json
{
  "titulo": "Dom Casmurro - Edicao Revisada",
  "isbn": "9788535914849",
  "anoPublicacao": 1899,
  "numeroPaginas": 300,
  "autor": {
    "id": 1
  }
}
```

## Evidencias de teste sugeridas

Tirar prints ou exportar colecao do Insomnia/Postman demonstrando:

1. `POST /autores` retornando `201`
2. `GET /autores` retornando `200`
3. `GET /autores/{id}` retornando `200`
4. `PUT /autores/{id}` retornando `200`
5. `DELETE /autores/{id}` retornando `204`
6. `POST /livros` retornando `201`
7. `GET /livros` retornando `200`
8. `GET /livros/{id}` retornando `200`
9. `GET /livros/autor/{autorId}` retornando `200`
10. `PUT /livros/{id}` retornando `200`
11. `DELETE /livros/{id}` retornando `204`

Tambem vale mostrar exemplos de erro:

- `GET /autores/999` retornando `404`
- `POST /livros` com ano futuro retornando `400`
- `POST /livros` com `numeroPaginas = 0` retornando `400`
- `POST /livros` com ISBN duplicado retornando `400`

## Testes

```bash
mvn test
```
