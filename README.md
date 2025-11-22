# Pet Friends API 🐾

Aplicação Java Spring Boot para gerenciamento de PetShop.

Esta API vai além do CRUD tradicional: ela implementa uma arquitetura **CQRS (Command Query Responsibility Segregation)** e **Event Sourcing** para o módulo de Pedidos, utilizando o **Axon Framework**.

## 🛠️ Tecnologias Utilizadas

* **Java 21+**
* **Spring Boot 3**
* **Axon Framework** (CQRS & Event Sourcing)
* **Spring Data JPA**
* **H2 Database** (Banco em memória)
* **OpenAPI / Swagger** (Documentação)

---

## 🚀 Como executar

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/AndreFerrarez/PetFrineds.git](https://github.com/AndreFerrarez/PetFrineds.git)

cd PetFrineds
mvn spring-boot:run


## Acesse a documentação interativa (Swagger): Abra no seu navegador: http://localhost:8080/swagger-ui/index.html


## Como Testar (CQRS - Pedidos)
O fluxo de pedidos utiliza comandos e eventos. Siga os passos abaixo para testar:

1. Criar um Pedido (Command)
   Envia um comando para o Aggregate, que gera um evento e salva a projeção no banco.

Rota: POST /pedidos

Body (JSON): 

{
"customerId": 1,
"productId": 50
}

Resposta: Você receberá um UUID (ex: 3e32b167-d5c8...). Copie este ID.

### Consultar um Pedido (Query)
Busca a projeção atualizada do pedido pelo ID gerado.

Rota: GET /pedidos/{id}

Exemplo: http://localhost:8080/pedidos/3e32b167-d5c8-4935-b329-b7188164619d

Resposta Esperada:

{
"id": "3e32b167-d5c8-4935-b329-b7188164619d",
"customerId": 1,
"productId": 50,
"status": "CREATED"
}


### Outros Endpoints (CRUD)
A aplicação também mantém o gerenciamento padrão das outras entidades:

Funcionários: POST /employees

Produtos: GET /products

Clientes: GET /customers

Exemplo de JSON para criar Funcionário:

JSON

{
"name": "John Doe",
"role": "Veterinarian",
"email": "john@example.com"
}

## Autor
Desenvolvido por André Ferrarez.