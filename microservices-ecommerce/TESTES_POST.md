# 📝 Testes POST - Inserir Dados no Banco

## 🎯 Endpoints POST Disponíveis

### 1️⃣ Currency Service - Adicionar Nova Conversão

**URL:** `POST http://localhost:8001/currency-service`

**Body (JSON):**
```json
{
  "from": "USD",
  "to": "ARS",
  "conversionFactor": 350.50
}
```

**Teste com curl:**
```bash
curl -X POST http://localhost:8001/currency-service ^
  -H "Content-Type: application/json" ^
  -d "{\"from\":\"USD\",\"to\":\"ARS\",\"conversionFactor\":350.50}"
```

**Resposta Esperada:**
```json
{
  "id": 7,
  "from": "USD",
  "to": "ARS",
  "conversionFactor": 350.50,
  "convertedValue": null,
  "environment": null
}
```

### 2️⃣ Product Service - Adicionar Novo Produto

**URL:** `POST http://localhost:8100/product-service`

**Body (JSON):**
```json
{
  "name": "Mouse Logitech MX Master",
  "category": "Electronics",
  "price": 99.99,
  "stock": 50
}
```

**Teste com curl:**
```bash
curl -X POST http://localhost:8100/product-service ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Mouse Logitech MX Master\",\"category\":\"Electronics\",\"price\":99.99,\"stock\":50}"
```

**Resposta Esperada:**
```json
{
  "id": 6,
  "name": "Mouse Logitech MX Master",
  "category": "Electronics",
  "price": 99.99,
  "stock": 50,
  "currency": null,
  "environment": null
}
```

## 🧪 Testando com Postman

### Currency Service POST:

1. **Método:** POST
2. **URL:** `http://localhost:8001/currency-service`
3. **Headers:**
   - Key: `Content-Type`
   - Value: `application/json`
4. **Body → raw → JSON:**
```json
{
  "from": "USD",
  "to": "CAD",
  "conversionFactor": 1.35
}
```
5. **Clique em Send**

### Product Service POST:

1. **Método:** POST
2. **URL:** `http://localhost:8100/product-service`
3. **Headers:**
   - Key: `Content-Type`
   - Value: `application/json`
4. **Body → raw → JSON:**
```json
{
  "name": "Teclado Mecânico Keychron",
  "category": "Electronics",
  "price": 149.99,
  "stock": 30
}
```
5. **Clique em Send**

## ✅ Verificar no Banco de Dados

Após inserir, verifique no MySQL:

```sql
-- Ver nova conversão
USE currency_service;
SELECT * FROM tb_currency ORDER BY id DESC LIMIT 1;

-- Ver novo produto
USE product_service;
SELECT * FROM tb_product ORDER BY id DESC LIMIT 1;
```

## 🔄 Testar o Fluxo Completo

### 1. Adicionar nova conversão USD → CAD:
```bash
curl -X POST http://localhost:8001/currency-service ^
  -H "Content-Type: application/json" ^
  -d "{\"from\":\"USD\",\"to\":\"CAD\",\"conversionFactor\":1.35}"
```

### 2. Adicionar novo produto:
```bash
curl -X POST http://localhost:8100/product-service ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Webcam Logitech C920\",\"category\":\"Electronics\",\"price\":79.99,\"stock\":40}"
```

### 3. Buscar o produto na nova moeda:
```bash
curl http://localhost:8100/product-service/6/CAD
```

**Resposta esperada:**
```json
{
  "id": 6,
  "name": "Webcam Logitech C920",
  "category": "Electronics",
  "price": 107.99,
  "stock": 40,
  "currency": "CAD",
  "environment": "8100"
}
```

## 📋 Exemplos de Dados para Testar

### Conversões de Moeda:
```json
{"from": "USD", "to": "MXN", "conversionFactor": 17.50}
{"from": "EUR", "to": "BRL", "conversionFactor": 5.70}
{"from": "GBP", "to": "USD", "conversionFactor": 1.27}
```

### Produtos:
```json
{"name": "Monitor LG 27 Ultrawide", "category": "Electronics", "price": 399.99, "stock": 15}
{"name": "Cadeira Gamer DXRacer", "category": "Furniture", "price": 299.99, "stock": 20}
{"name": "SSD Samsung 1TB", "category": "Electronics", "price": 89.99, "stock": 100}
```

## 🎥 Para o Vídeo

Demonstre:
1. Inserir nova conversão via POST
2. Inserir novo produto via POST
3. Verificar no banco de dados
4. Buscar o produto com a nova conversão
5. Mostrar que os dados foram persistidos

## 📝 Observações

- Os campos `id` são gerados automaticamente (AUTO_INCREMENT)
- Campos `@Transient` (currency, environment, convertedValue) não são salvos no banco
- Após inserir, os dados ficam permanentes no banco de dados
- Você pode usar GET para consultar os dados inseridos
