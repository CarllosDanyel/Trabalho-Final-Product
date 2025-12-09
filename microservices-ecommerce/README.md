# 🛒 Arquitetura de Microsserviços E-Commerce

Sistema de E-commerce distribuído implementado com arquitetura de microsserviços usando Spring Boot.

## 📋 Arquitetura

### Microsserviços Implementados:

1. **currency-service** (Portas 8001 e 8002)
   - Responsável pela conversão de moedas
   - Base de dados: `currency_service`
   - Tabela: `tb_currency`

2. **product-service** (Porta 8100)
   - Gerencia o catálogo de produtos
   - Base de dados: `product_service`
   - Tabela: `tb_product`
   - Consome: `currency-service`

3. **order-service** (Portas 8200 e 8201)
   - Gerencia pedidos de clientes
   - Base de dados: `order_service`
   - Tabelas: `tb_order` e `tb_order_item` (relacionamento 1:N)
   - Consome: `product-service` → `currency-service`

## 🔄 Fluxo de Comunicação

```
Cliente → order-service → product-service → currency-service
```

## 🗄️ Pré-requisitos

- Java 17+
- Maven 3.6+
- MySQL 8.0+
- Criar os bancos de dados:

```sql
CREATE DATABASE currency_service;
CREATE DATABASE product_service;
CREATE DATABASE order_service;
```

## 🚀 Como Executar

### 1. Executar currency-service (Instância 1 - Porta 8001)
```bash
cd currency-service
mvn spring-boot:run
```

### 2. Executar currency-service (Instância 2 - Porta 8002)
```bash
cd currency-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8002
```

### 3. Executar product-service (Porta 8100)
```bash
cd product-service
mvn spring-boot:run
```

### 4. Executar order-service (Instância 1 - Porta 8200)
```bash
cd order-service
mvn spring-boot:run
```

### 5. Executar order-service (Instância 2 - Porta 8201)
```bash
cd order-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8201
```

## 🧪 Testando os Endpoints

### Serviço de Moedas (Currency Service)
```bash
# Converter 100 USD para BRL
curl http://localhost:8001/currency-service/100/USD/BRL

# Testar instância 2
curl http://localhost:8002/currency-service/100/USD/EUR
```

### Serviço de Produtos (Product Service)
```bash
# Obter produto 1 em BRL
curl http://localhost:8100/product-service/1/BRL

# Obter produto 2 em EUR
curl http://localhost:8100/product-service/2/EUR
```

### Serviço de Pedidos (Order Service)
```bash
# Obter pedido 1 em BRL
curl http://localhost:8200/order-service/1/BRL

# Testar instância 2
curl http://localhost:8201/order-service/2/EUR
```

## 📊 Estrutura do Banco de Dados

### currency_service.tb_currency
- id (PK)
- from_currency (moeda de origem)
- to_currency (moeda de destino)
- conversion_factor (fator de conversão)

### product_service.tb_product
- id (PK)
- name (nome)
- category (categoria)
- price (preço em USD)
- stock (estoque)

### order_service.tb_order
- id (PK)
- customer_name (nome do cliente)
- order_date (data do pedido)
- status (status)
- total_amount (valor total)

### order_service.tb_order_item
- id (PK)
- order_id (FK → tb_order)
- product_id (id do produto)
- product_name (nome do produto)
- quantity (quantidade)
- unit_price (preço unitário)
- subtotal (subtotal)

## 🎯 Conceitos de Sistemas Distribuídos Implementados

✅ **Múltiplas Instâncias**: currency-service e order-service rodando em portas diferentes
✅ **Banco de Dados Independente**: Cada microsserviço tem seu próprio BD
✅ **Comunicação REST**: RestTemplate para comunicação síncrona
✅ **Relacionamento de Tabelas**: Order ↔ OrderItem (1:N)
✅ **Flyway**: Versionamento e migração de banco de dados
✅ **Tratamento de Exceções**: Tratamento global de exceções
✅ **Campos Transientes**: Campos não persistidos (environment, convertedValue)

## 👥 Equipe

- [Nome do Aluno 1]
- [Nome do Aluno 2]
- [Nome do Aluno 3]

## 📹 Vídeo de Apresentação

[Link do vídeo - 30-40 minutos]

## 📝 Observações

- Todas as migrações Flyway são executadas automaticamente na inicialização
- Os preços dos produtos são armazenados em USD e convertidos dinamicamente
- O campo `environment` mostra qual instância do microsserviço respondeu à requisição
- Cada microsserviço possui tratamento de exceções personalizado
- Os dados de teste são inseridos automaticamente pelos scripts Flyway

## 🛠️ Tecnologias Utilizadas

- **Spring Boot 3.2.1**: Framework principal
- **Spring Data JPA**: Persistência de dados
- **MySQL 8.0**: Banco de dados relacional
- **Flyway**: Migração de banco de dados
- **RestTemplate**: Comunicação entre serviços
- **Maven**: Gerenciamento de dependências

## 📚 Estrutura de Pacotes

Cada microsserviço segue a mesma estrutura:
```
src/main/java/com/ecommerce/{service}/
├── model/          # Entidades JPA
├── repository/     # Repositórios JPA
├── service/        # Lógica de negócio
├── controller/     # Endpoints REST
├── exception/      # Exceções customizadas
└── response/       # DTOs de resposta
```

## 🔧 Configuração do Banco de Dados

Altere as credenciais em `application.properties` de cada serviço se necessário:
```properties
spring.datasource.username=root
spring.datasource.password=root
```

## 📖 Documentação Adicional

Consulte o arquivo `ARCHITECTURE.md` para detalhes completos sobre a arquitetura e fluxos de comunicação.
