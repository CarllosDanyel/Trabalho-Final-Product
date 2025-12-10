# 🎮 Guia Completo de Testes - E-Commerce

Agora você pode fazer **TUDO** no seu e-commerce: consultar, adicionar e atualizar dados!

## 🏪 1. CURRENCY SERVICE - Gerenciar Moedas

### 📋 Listar Todas as Moedas (GET)
**No navegador:** `http://localhost:8001/currency-service`

**Resposta:** Lista com todas as conversões disponíveis

### 💰 Adicionar Nova Moeda (POST)
**Postman:**
- **Método:** POST
- **URL:** `http://localhost:8001/currency-service`
- **Body (JSON):**
```json
{
  "from": "USD",
  "to": "ARS",
  "conversionFactor": 350.50
}
```

### ✏️ Atualizar Taxa de Conversão (PUT)
**Postman:**
- **Método:** PUT
- **URL:** `http://localhost:8001/currency-service/1`
- **Body (JSON):**
```json
{
  "from": "USD",
  "to": "BRL",
  "conversionFactor": 5.50
}
```

### 🔄 Testar Conversão (GET)
**No navegador:** `http://localhost:8001/currency-service/100/USD/ARS`

## 📱 2. PRODUCT SERVICE - Gerenciar Produtos

### 📋 Listar Todos os Produtos (GET)
**No navegador:** `http://localhost:8100/product-service`

### 🛍️ Adicionar Novo Produto (POST)
**Postman:**
- **Método:** POST
- **URL:** `http://localhost:8100/product-service`
- **Body (JSON):**
```json
{
  "name": "Samsung Galaxy S24 Ultra",
  "category": "Smartphones",
  "price": 1299.99,
  "stock": 25
}
```

### ✏️ Atualizar Produto (PUT)
**Postman:**
- **Método:** PUT
- **URL:** `http://localhost:8100/product-service/1`
- **Body (JSON):**
```json
{
  "name": "Notebook Dell Inspiron 15 - ATUALIZADO",
  "category": "Laptops",
  "price": 999.99,
  "stock": 10
}
```

### 🔍 Buscar Produto Específico (GET)
**No navegador:** `http://localhost:8100/product-service/6/BRL`

## 📦 3. ORDER SERVICE - Gerenciar Pedidos

### 📋 Listar Todos os Pedidos (GET)
**No navegador:** `http://localhost:8200/order-service`

### 🛒 Criar Novo Pedido (POST)
**Postman:**
- **Método:** POST
- **URL:** `http://localhost:8200/order-service`
- **Body (JSON):**
```json
{
  "customerName": "Maria Oliveira",
  "status": "PENDING",
  "totalAmount": 599.99,
  "items": []
}
```

### 📝 Atualizar Status do Pedido (PUT)
**Postman:**
- **Método:** PUT
- **URL:** `http://localhost:8200/order-service/1/status`
- **Body (JSON):**
```json
{
  "status": "CONFIRMED"
}
```

### 🔍 Buscar Pedido Específico (GET)
**No navegador:** `http://localhost:8200/order-service/4/BRL`

## 🧪 Sequência de Testes Completa

### Cenário: "Expandindo o E-Commerce"

#### 1️⃣ Adicionar Nova Moeda (Peso Mexicano)
```json
POST http://localhost:8001/currency-service
{
  "from": "USD",
  "to": "MXN",
  "conversionFactor": 17.50
}
```

#### 2️⃣ Adicionar Produto Novo (AirPods)
```json
POST http://localhost:8100/product-service
{
  "name": "Apple AirPods Pro 2",
  "category": "Audio",
  "price": 249.99,
  "stock": 50
}
```

#### 3️⃣ Testar Produto na Nova Moeda
```
GET http://localhost:8100/product-service/6/MXN
```
**Resultado:** AirPods custando 4.374,83 pesos mexicanos

#### 4️⃣ Criar Pedido para o Novo Produto
```json
POST http://localhost:8200/order-service
{
  "customerName": "Carlos Rodriguez",
  "status": "PENDING",
  "totalAmount": 249.99
}
```

#### 5️⃣ Atualizar Status do Pedido
```json
PUT http://localhost:8200/order-service/4/status
{
  "status": "SHIPPED"
}
```

## 📊 Exemplos de Dados para Testar

### 💱 Mais Conversões de Moeda:
```json
{"from": "USD", "to": "CHF", "conversionFactor": 0.88}
{"from": "USD", "to": "AUD", "conversionFactor": 1.52}
{"from": "EUR", "to": "JPY", "conversionFactor": 162.30}
{"from": "GBP", "to": "CAD", "conversionFactor": 1.71}
```

### 🛍️ Mais Produtos:
```json
{"name": "MacBook Air M3", "category": "Laptops", "price": 1199.99, "stock": 15}
{"name": "Nintendo Switch OLED", "category": "Games", "price": 349.99, "stock": 40}
{"name": "Kindle Paperwhite", "category": "E-readers", "price": 139.99, "stock": 75}
{"name": "Echo Dot 5ª Geração", "category": "Smart Home", "price": 49.99, "stock": 200}
```

### 📦 Mais Pedidos:
```json
{"customerName": "Ana Costa", "status": "PENDING", "totalAmount": 899.99}
{"customerName": "Roberto Silva", "status": "PROCESSING", "totalAmount": 1599.98}
{"customerName": "Fernanda Lima", "status": "PENDING", "totalAmount": 299.99}
```

## 🎯 Testes de Atualização (PUT)

### Atualizar Taxa de Câmbio:
```json
PUT http://localhost:8001/currency-service/1
{
  "from": "USD",
  "to": "BRL",
  "conversionFactor": 5.80
}
```

### Atualizar Estoque de Produto:
```json
PUT http://localhost:8100/product-service/2
{
  "name": "iPhone 15 Pro Max",
  "category": "Smartphones",
  "price": 1399.99,
  "stock": 5
}
```

### Atualizar Status de Pedido:
```json
PUT http://localhost:8200/order-service/2/status
{
  "status": "DELIVERED"
}
```

## 🔍 Verificar no Banco de Dados

Após cada teste, confira no MySQL:

```sql
-- Ver todas as moedas
USE currency_service;
SELECT * FROM tb_currency;

-- Ver todos os produtos
USE product_service;
SELECT * FROM tb_product;

-- Ver todos os pedidos
USE order_service;
SELECT * FROM tb_order;
```

## 🎬 Roteiro para o Vídeo (15 minutos)

### "Demonstrando CRUD Completo"

1. **Listar dados existentes** (2 min)
   - GET em todos os serviços

2. **Adicionar novos dados** (5 min)
   - POST nova moeda
   - POST novo produto
   - POST novo pedido

3. **Atualizar dados** (3 min)
   - PUT taxa de câmbio
   - PUT estoque do produto
   - PUT status do pedido

4. **Testar integração** (3 min)
   - Buscar produto na nova moeda
   - Mostrar no banco de dados

5. **Conclusão** (2 min)
   - "Agora temos um e-commerce completo!"

## 🏆 Status dos Pedidos Disponíveis

- `PENDING` - Aguardando pagamento
- `CONFIRMED` - Pagamento confirmado
- `PROCESSING` - Preparando para envio
- `SHIPPED` - Enviado
- `DELIVERED` - Entregue
- `CANCELLED` - Cancelado

## 💡 Dicas para Demonstração

1. **Conte uma história:** "Vamos expandir nossa loja para o México"
2. **Mostre o antes e depois:** Lista antes e depois de adicionar
3. **Explique o valor:** "Agora nossos clientes mexicanos podem comprar"
4. **Mostre no banco:** "Veja como ficou salvo no MySQL"

## 🎯 Endpoints Resumo

### Currency Service (8001/8002):
- `GET /currency-service` - Listar todas
- `POST /currency-service` - Adicionar nova
- `PUT /currency-service/{id}` - Atualizar
- `GET /currency-service/{amount}/{from}/{to}` - Converter

### Product Service (8100):
- `GET /product-service` - Listar todos
- `POST /product-service` - Adicionar novo
- `PUT /product-service/{id}` - Atualizar
- `GET /product-service/{id}/{currency}` - Buscar com conversão

### Order Service (8200/8201):
- `GET /order-service` - Listar todos
- `POST /order-service` - Criar novo
- `PUT /order-service/{id}/status` - Atualizar status
- `GET /order-service/{id}/{currency}` - Buscar com conversão

Agora você tem um **CRUD completo** em todos os microsserviços! 🚀