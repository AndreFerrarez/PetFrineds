# Pet Friends API 🐾

Aplicação Java Spring Boot para gerenciamento de PetShop.

Esta API vai além do CRUD tradicional: ela implementa uma arquitetura **CQRS (Command Query Responsibility Segregation)** e **Event Sourcing** para o módulo de Pedidos, utilizando o **Axon Framework**.

## 🛠️ Tecnologias Utilizadas

* **Java 17+**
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
   ```

## 📡 Arquitetura Orientada a Eventos & Observabilidade

O projeto evoluiu para uma arquitetura distribuída, simulando microsserviços desacoplados (**Almoxarifado** e **Transporte**) que reagem assincronamente à criação de pedidos.

### 🐳 Infraestrutura Necessária (Docker)

Antes de rodar a aplicação, é necessário subir os containers do RabbitMQ (Mensageria) e do Zipkin (Observabilidade).

**1. RabbitMQ (Message Broker)**

Responsável por entregar os eventos de `Pedido` para `Almoxarifado` e `Transporte`.
   ```bash
    docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
   ```

**Zipkin (Distributed Tracing) Responsável por rastrear o tempo de resposta e o caminho das requisições entre os serviços.**
   ```bash
    docker run -d --name zipkin -p 9411:9411 openzipkin/zipkin
   ```

## Acesse a documentação interativa (Swagger): Abra no seu navegador: http://localhost:8080/swagger-ui/index.html
- Documentação e Teste das APIs

## Acesse o Zipkin no navegador: http://localhost:9411/zipkin/
- Visualização de traces e latência

## Acesse o RabbitMQ no navegador: http://localhost:15672 
- Painel de gestão das filas e mensagens
- user : guest
- password: guest

## Acesse: http://localhost:8080/h2-console
- Banco de dados em memória 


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


## Gere um Pedido:
- Vá no Swagger (POST /pedidos).
- Execute um pedido com qualquer JSON.

**Verifique o Processamento Assíncrono:**
- Olhe o Console da IDE: Você verá logs do ALMOXARIFADO e TRANSPORTE processando a mensagem.

**Verifique a Observabilidade:**
- Acesse o Zipkin.
- Clique em Run Query.
- Clique em Show no trace mais recente para ver o gráfico de tempo (Latency Waterfall).


## Autor
Desenvolvido por André Ferrarez.