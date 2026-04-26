# 🚀 API Backend com Spring Boot + JWT

Este projeto é uma API backend desenvolvida com **Spring Boot**, utilizando:

- Spring Security + JWT  
- Spring Data JPA (Hibernate)  
- PostgreSQL  
- Swagger (OpenAPI)  
- DTOs e boas práticas de arquitetura  

---

## 📋 Pré-requisitos

Antes de executar o projeto, você precisa ter instalado:

- **Java JDK 17 ou superior**
- **Maven**
- **Git** (opcional, para clonar o repositório)

---

## ☕ Instalando o JDK

### Windows / Linux / macOS

1. Acesse um dos sites oficiais:
   - https://www.oracle.com/java/technologies/downloads/
   - https://adoptium.net/

2. Baixe o **JDK 17 (LTS)** ou superior

3. Instale normalmente seguindo o assistente

4. Verifique se o Java foi instalado corretamente:

```bash
java -version
```

---

## 📦 Instalando o Maven

Verifique se o Maven já está instalado:

```bash
mvn -version
```

Caso não esteja instalado, faça o download em:

https://maven.apache.org/download.cgi

---

## ⚙️ Configuração do projeto

Edite o arquivo:

```
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/admin
spring.datasource.username=admin
spring.datasource.password=123456

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect

server.port=3001
```

---

## ▶️ Executando o projeto

### Via Maven

```bash
mvn spring-boot:run
```

### Gerando JAR

```bash
mvn clean package
java -jar target/*.jar
```

---

## 🌐 Acessando a aplicação

- API: http://localhost:3001  
- Swagger: http://localhost:3001/swagger-ui/index.html  

---

## 🔐 Autenticação (JWT)

1. Criar usuário: `POST /users`  
2. Login: `POST /auth/login`  
3. Usar token no header:

```
Authorization: Bearer JWT_TOKEN
```

---

## 📌 Estrutura do Projeto

```
controller
service
repository
entity
dto
security
config
exception
```

---

## 🧠 Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- PostgreSQL
- Swagger (OpenAPI)
