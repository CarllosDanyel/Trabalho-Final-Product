# 🧪 Como Testar os Microsserviços

## 📋 Pré-requisitos

1. **MySQL rodando** na porta 3306
2. **Java 17+** instalado
3. **Maven** instalado
4. **Bancos de dados criados:**
```sql
CREATE DATABASE currency_service;
CREATE DATABASE product_service;
CREATE DATABASE order_service;
```

⚠️ **Se tiver problemas ao iniciar, consulte:** [SOLUCAO_ERROS.md](SOLUCAO_ERROS.md)

## 🚀 Passo 1: Iniciar os Serviços

### Ordem de Inicialização:
1. Currency Service (porta 8001)
2. Currency Service (porta 8002) - segunda instância
3. Product Service (porta 8100)
4. Order Service (porta 8200)
5. Order Service (porta 8201) - segunda instância

### Comandos:

**Terminal 1 - Currency Service (8001):**
```bash
cd currency-service
mvn spring-boot:run
```

**Terminal 2 - Currency Service (8002):**
```bash
cd currency-service
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8002"
```

**Terminal 3 - Product Service (8100):**
```bash
cd product-service
mvn spring-boot:run
```

**Terminal 4 - Order Service (8200):**
```bash
cd order-service
mvn spring-boot:run
```

**Terminal 5 - Order Service (8201):**
```bash
cd order-service
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8201"
```

**OU use o script:**
```bash
start-all-services.bat
```

## 🧪 Passo 2: Testar os Endpoints

### 1️⃣ Testar Currency Service

**Teste 1: Converter USD para BRL (Instância 8001)**
```bash
curl http://localhost:8001/currency-service/100/USD/BRL
```

**Resposta Esperada:**
```json
{
  "id": 1,
  "from": "USD",
  "to": "BRL",
  "conversionFactor": 5.25,
  "convertedValue": 525.00,
  "environment": "8001"
}
```

**Teste 2: Converter USD para EUR (Instância 8002)**
```bash
curl http://localhost:8002/currency-service/100/USD/EUR
```

**Resposta Esperada:**
```json
{
  "id": 2,
  "from": "USD",
  "to": "EUR",
  "conversionFactor": 0.92,
  "convertedValue": 92.00,
  "environment": "8002"
}
```

**Teste 3: Outras conversões**
```bash
curl http://localhost:8001/currency-service/50/USD/GBP
curl http://localhost:8001/currency-service/1000/USD/JPY
curl http://localhost:8001/currency-service/100/BRL/USD
```

### 2️⃣ Testar Product Service

**Teste 1: Buscar Produto 1 em BRL**
```bash
curl http://localhost:8100/product-service/1/BRL
```

**Resposta Esperada:**
```json
{
  "id": 1,
  "name": "Notebook Dell Inspiron",
  "category": "Electronics",
  "price": 4724.95,
  "stock": 15,
  "currency": "BRL",
  "environment": "8100"
}
```

**Teste 2: Buscar Produto 2 em EUR**
```bash
curl http://localhost:8100/product-service/2/EUR
```

**Teste 3: Buscar Produto 3 em GBP**
```bash
curl http://localhost:8100/product-service/3/GBP
```

**Teste 4: Buscar Produto 5 em JPY**
```bash
curl http://localhost:8100/product-service/5/JPY
```

### 3️⃣ Testar Order Service

**Teste 1: Buscar Pedido 1 em BRL (Instância 8200)**
```bash
curl http://localhost:8200/order-service/1/BRL
```

**Resposta Esperada:**
```json
{
  "id": 1,
  "customerName": "João Silva",
  "orderDate": "2024-12-01T10:30:00",
  "status": "PENDING",
  "totalAmount": 1549.98,
  "items": [
    {
      "id": 1,
      "productId": 2,
      "productName": "iPhone 15 Pro",
      "quantity": 1,
      "unitPrice": 6299.95,
      "subtotal": 6299.95
    },
    {
      "id": 2,
      "productId": 4,
      "productName": "Sony Headphones WH-1000XM5",
      "quantity": 1,
      "unitPrice": 1837.45,
      "subtotal": 1837.45
    }
  ],
  "environment": "8200"
}
```

**Teste 2: Buscar Pedido 2 em EUR (Instância 8201)**
```bash
curl http://localhost:8201/order-service/2/EUR
```

**Teste 3: Buscar Pedido 3 em USD**
```bash
curl http://localhost:8200/order-service/3/USD
```

## 🌐 Testar no Navegador

Abra as URLs diretamente no navegador:

### Currency Service:
- http://localhost:8001/currency-service/100/USD/BRL
- http://localhost:8002/currency-service/100/USD/EUR

### Product Service:
- http://localhost:8100/product-service/1/BRL
- http://localhost:8100/product-service/2/EUR
- http://localhost:8100/product-service/3/GBP

### Order Service:
- http://localhost:8200/order-service/1/BRL
- http://localhost:8201/order-service/2/EUR

## 🔍 Verificar Conceitos de Sistemas Distribuídos

### 1. Múltiplas Instâncias
Teste a mesma requisição em portas diferentes e observe o campo `environment`:

```bash
curl http://localhost:8001/currency-service/100/USD/BRL
# environment: "8001"

curl http://localhost:8002/currency-service/100/USD/BRL
# environment: "8002"
```

### 2. Comunicação entre Microsserviços
Ao chamar o Order Service, observe que ele:
1. Busca o pedido no seu banco
2. Chama o Product Service para cada item
3. O Product Service chama o Currency Service
4. Retorna tudo convertido

```bash
curl http://localhost:8200/order-service/1/BRL
```

### 3. Banco de Dados Independente
Cada serviço tem seu próprio banco:
```sql
-- Verificar dados do Currency Service
USE currency_service;
SELECT * FROM tb_currency;

-- Verificar dados do Product Service
USE product_service;
SELECT * FROM tb_product;

-- Verificar dados do Order Service
USE order_service;
SELECT * FROM tb_order;
SELECT * FROM tb_order_item;
```

## ❌ Testar Erros

### Moeda não encontrada:
```bash
curl http://localhost:8001/currency-service/100/USD/XYZ
```
**Resposta:** 404 - "Conversão de moeda não encontrada"

### Produto não encontrado:
```bash
curl http://localhost:8100/product-service/999/BRL
```
**Resposta:** 404 - "Produto não encontrado com id: 999"

### Pedido não encontrado:
```bash
curl http://localhost:8200/order-service/999/BRL
```
**Resposta:** 404 - "Pedido não encontrado com id: 999"

## 📊 Checklist de Testes

### Currency Service
- [ ] Conversão USD → BRL (8001)
- [ ] Conversão USD → EUR (8002)
- [ ] Conversão USD → GBP
- [ ] Conversão USD → JPY
- [ ] Conversão BRL → USD
- [ ] Erro: Moeda não encontrada

### Product Service
- [ ] Produto 1 em BRL
- [ ] Produto 2 em EUR
- [ ] Produto 3 em GBP
- [ ] Produto 5 em JPY
- [ ] Erro: Produto não encontrado

### Order Service
- [ ] Pedido 1 em BRL (8200)
- [ ] Pedido 2 em EUR (8201)
- [ ] Pedido 3 em USD
- [ ] Erro: Pedido não encontrado

### Sistemas Distribuídos
- [ ] Múltiplas instâncias respondendo
- [ ] Campo `environment` diferente por instância
- [ ] Comunicação entre serviços funcionando
- [ ] Cada serviço com seu banco de dados

## 🎥 Para o Vídeo

### Demonstração Sugerida (10 minutos):

1. **Mostrar serviços rodando** (1 min)
   - Mostrar 5 terminais com os serviços

2. **Testar Currency Service** (2 min)
   - Testar nas duas instâncias (8001 e 8002)
   - Mostrar campo `environment` diferente

3. **Testar Product Service** (2 min)
   - Buscar produto em BRL
   - Buscar produto em EUR
   - Explicar que chama o Currency Service

4. **Testar Order Service** (3 min)
   - Buscar pedido completo em BRL
   - Mostrar itens com preços convertidos
   - Testar na segunda instância (8201)

5. **Verificar Banco de Dados** (2 min)
   - Mostrar 3 bancos separados
   - Mostrar tabelas e dados

## 🛠️ Ferramentas Úteis

### Postman
Importe as requisições:
```
GET http://localhost:8001/currency-service/100/USD/BRL
GET http://localhost:8100/product-service/1/BRL
GET http://localhost:8200/order-service/1/BRL
```

### MySQL Workbench
Conecte e visualize os 3 bancos de dados

### Navegador
Use extensões JSON Viewer para melhor visualização

## 📝 Observações

- Aguarde 30-60 segundos após iniciar cada serviço
- O Flyway cria e popula as tabelas automaticamente
- Os preços são armazenados em USD e convertidos dinamicamente
- O campo `environment` mostra qual instância respondeu
