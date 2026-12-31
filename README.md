# 🛒 Spring Boot 4 CRUD com Testcontainers & Docker Compose

Este projeto é uma API REST desenvolvida para gerenciamento de produtos, focada em demonstrar práticas modernas de **testes de integração** e **orquestração de infraestrutura** local.

## 🏗️ Diferenciais Tecnológicos

* **Spring Boot 4**: Versão mais recente do ecossistema Java para alta performance.
* **Testcontainers**: Testes de integração realizados contra uma instância real do PostgreSQL 🐘 em vez de bancos em memória (como H2), garantindo fidelidade ao ambiente de produção.
* **Spring Docker Compose**: Gerenciamento automático do ciclo de vida do banco de dados de desenvolvimento ao iniciar a aplicação.
* **IntelliJ HTTP Client**: Documentação de endpoints (`products.http`) integrada diretamente ao ambiente de desenvolvimento.

## 🗺️ Fluxo de Dados da Aplicação

O diagrama abaixo ilustra como a requisição viaja desde o cliente até o banco de dados orquestrado:

```mermaid
graph TD
    A[Usuário / IntelliJ HTTP Client] -- POST /products --> B(ProductController)
    B -- Injeção de Dependência --> C(ProductRepository)
    C -- Spring Data JPA / Hibernate --> D{PostgreSQL no Docker}
    D -- Persistência Real --> E[(Database)]

```

## 🚀 Como Executar

### Pré-requisitos

* **Docker Desktop** instalado e rodando 🐋
* **JDK 17** ou superior ☕
* **Maven 3.8+**

### Passos

1. Clone o repositório.
2. Defina a variável de ambiente `DB_PASSWORD` com a senha que o banco local deve usar.
3. O Spring Boot detectará o arquivo `docker-compose.yml` e subirá o banco automaticamente.
4. Execute a aplicação:
```bash
./mvnw spring-boot:run

```


4. Acesse a lista de produtos em: `http://localhost:8080/products`

## 🔗 Endpoints da API

### 1. Listar Produtos

* **URL:** `/products`
* **Método:** `GET`
* **Resposta:** `200 OK` com lista de JSON.

### 2. Cadastrar Produto

* **URL:** `/products`
* **Método:** `POST`
* **Corpo (JSON):**
```json
{
  "name": "Teclado Mecânico",
  "price": 350.00
}

```



## 🧪 Estratégia de Testes

Os testes utilizam `@ServiceConnection` para que o Spring configure automaticamente a conexão com o container de teste sem necessidade de propriedades manuais de JDBC.

```java
@Testcontainers
@SpringBootTest
@ActiveProfiles("test")
class ProductRepositoryTest {
    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");
}