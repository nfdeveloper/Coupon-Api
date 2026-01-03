# Coupon API

API RESTful para gerenciamento de cupons de desconto, desenvolvida com Java e Spring Boot.

## 🚀 Tecnologias Utilizadas

*   **Java 21**: Linguagem de programação.
*   **Spring Boot 3.3.1**: Framework principal.
*   **Spring Data JPA**: Persistência de dados.
*   **H2 Database**: Banco de dados em memória (para desenvolvimento/testes).
*   **Lombok**: Redução de código boilerplate.
*   **SpringDoc OpenAPI (Swagger)**: Documentação da API.
*   **JUnit 5 & Mockito**: Testes unitários e mocks.
*   **Docker & Docker Compose**: Containerização da aplicação.

## 📋 Pré-requisitos

*   Java JDK 21
*   Maven 3.8+
*   Docker e Docker Compose (opcional, para rodar via container)

---

## 🐳 Como rodar com Docker Compose (Recomendado)

Esta é a maneira mais simples de executar a aplicação, pois não requer a instalação do Java ou Maven na sua máquina local, apenas o Docker.

1.  Certifique-se de estar na raiz do projeto.
2.  Execute o comando:

```bash
docker-compose up --build
```

A aplicação estará disponível em: `http://localhost:8080`

---

## 💻 Como rodar localmente (Sem Docker)

Caso prefira rodar diretamente na sua máquina:

1.  Certifique-se de ter o JDK 21 e o Maven instalados.
2.  Na raiz do projeto, execute:

```bash
mvn spring-boot:run
```

Ou, se preferir gerar o .jar e executar:

```bash
mvn clean package
java -jar target/coupon_api-0.0.1-SNAPSHOT.jar
```

---

## 📖 Documentação da API (Swagger UI)

Com a aplicação rodando, você pode acessar a documentação interativa e testar os endpoints através do Swagger UI:

👉 **http://localhost:8080/swagger-ui.html**

---

## 🧪 Executando os Testes

Para rodar os testes unitários e verificar a cobertura de código:

```bash
mvn test
```

Após a execução, o relatório de cobertura do **JaCoCo** estará disponível em:
`target/site/jacoco/index.html`
