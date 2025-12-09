# 📖 Guia Completo de Execução

## 🎯 Passo a Passo para Executar o Projeto

### 1️⃣ Preparação do Ambiente

#### Verificar Instalações:
```bash
# Verificar Java
java -version
# Deve mostrar Java 17 ou superior

# Verificar Maven
mvn -version
# Deve mostrar Maven 3.6 ou superior

# Verificar MySQL
mysql --version
# Deve mostrar MySQL 8.0 ou superior
```

### 2️⃣ Configurar Banco de Dados

#### Opção A: Via Script SQL
```bash
# Entrar no MySQL
mysql -u root -p

# Executar o script
source setup-databases.sql
```

#### Opção B: Manualmente
```sql
CREATE DATABASE currency_service;
CREATE DATABASE product_service;
CREATE DATABASE order_service;
```

#### Configurar Credenciais:
Se suas credenciais do MySQL forem diferentes de `root/root`, altere nos arquivos:
- `currency-service/src/main/resources/application.properties`
- `product-service/src/main/resources/application.properties`
- `order-service/src/main/resources/application.properties`

```properties
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

### 3️⃣ Compilar os Projetos

```bash
# Compilar currency-service
cd currency-service
mvn clean install
cd ..

# Compilar product-service
cd product-service
mvn clean install
cd ..

# Compilar order-service
cd order-service
mvn clean install
cd ..
```

### 4️⃣ Executar os Microsserviços

#### Opção A: Usar Script Automático (Windows)
```bash
# Executa todos os serviços automaticamente
start-all-services.bat
```

#### Opção B: Executar Manualmente

**Terminal 1 - Currency Service (Porta 8001):**
```bash
cd currency-service
mvn spring-boot:run
```

**Terminal 2 - Currency Service (Porta 8002):**
```bash
cd currency-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8002
```

**Terminal 3 - Product Service (Porta 8100):**
```bash
cd product-service
mvn spring-boot:run
```

**Terminal 4 - Order Service (Porta 8200):**
```bash
cd order-service
mvn spring-boot:run
```

**Terminal 5 - Order Service (Porta 8201):**
```bash
cd order-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8201
```

### 5️⃣ Verificar se os Serviços Estão Rodando

Aguarde cerca de 30-60 segundos após iniciar cada serviço.

Você verá mensagens como:
```
Started CurrencyServiceApplication in X seconds
Started ProductServiceApplication in X seconds
Started OrderServiceApplication in X seconds
```

### 6️⃣ Testar os Endpoints

#### Opção A: Usar Script de Teste (Windows)
```bash
test-endpoints.bat
```

#### Opção B: Testar Manualmente

**Teste 1: Currency Service (Instância 1)**
```bash
curl http://localhost:8001/currency-service/100/USD/BRL
```
Resposta esperada:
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

**Teste 2: Currency Service (Instância 2)**
```bash
curl http://localhost:8002/currency-service/100/USD/EUR
```
Resposta esperada:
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

**Teste 3: Product Service**
```bash
curl http://localhost:8100/product-service/1/BRL
```
Resposta esperada:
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

**Teste 4: Order Service (Instância 1)**
```bash
curl http://localhost:8200/order-service/1/BRL
```
Resposta esperada:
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

**Teste 5: Order Service (Instância 2)**
```bash
curl http://localhost:8201/order-service/2/EUR
```

### 7️⃣ Testar no Navegador

Você também pode testar abrindo as URLs diretamente no navegador:

- http://localhost:8001/currency-service/100/USD/BRL
- http://localhost:8002/currency-service/50/USD/EUR
- http://localhost:8100/product-service/1/BRL
- http://localhost:8100/product-service/2/EUR
- http://localhost:8200/order-service/1/BRL
- http://localhost:8201/order-service/2/EUR

## 🔍 Verificando o Banco de Dados

### Conectar ao MySQL:
```bash
mysql -u root -p
```

### Verificar Dados do Currency Service:
```sql
USE currency_service;
SELECT * FROM tb_currency;
SELECT * FROM flyway_schema_history;
```

### Verificar Dados do Product Service:
```sql
USE product_service;
SELECT * FROM tb_product;
SELECT * FROM flyway_schema_history;
```

### Verificar Dados do Order Service:
```sql
USE order_service;
SELECT * FROM tb_order;
SELECT * FROM tb_order_item;
SELECT * FROM flyway_schema_history;
```

## ❌ Solução de Problemas

### Problema: Porta já em uso
**Erro:** `Port 8001 is already in use`

**Solução:**
```bash
# Windows
netstat -ano | findstr :8001
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8001
kill -9 <PID>
```

### Problema: Banco de dados não conecta
**Erro:** `Communications link failure`

**Soluções:**
1. Verificar se o MySQL está rodando
2. Verificar usuário e senha no `application.properties`
3. Verificar se os bancos de dados foram criados

### Problema: Flyway não executa
**Erro:** `Flyway migration failed`

**Solução:**
```sql
-- Limpar histórico do Flyway (CUIDADO: apaga dados)
DROP DATABASE currency_service;
DROP DATABASE product_service;
DROP DATABASE order_service;

-- Recriar bancos
CREATE DATABASE currency_service;
CREATE DATABASE product_service;
CREATE DATABASE order_service;
```

### Problema: Serviço não encontra outro serviço
**Erro:** `Connection refused` ao chamar outro microsserviço

**Soluções:**
1. Verificar se todos os serviços estão rodando
2. Verificar as portas corretas
3. Aguardar mais tempo para os serviços iniciarem completamente

### Problema: Maven não encontrado
**Erro:** `mvn: command not found`

**Solução:**
1. Instalar Maven: https://maven.apache.org/download.cgi
2. Adicionar ao PATH do sistema
3. Reiniciar o terminal

## 📊 Ordem de Inicialização Recomendada

1. **Currency Service** (8001 e 8002) - Base da pirâmide
2. **Product Service** (8100) - Depende do Currency
3. **Order Service** (8200 e 8201) - Depende do Product

Aguarde cada serviço inicializar completamente antes de iniciar o próximo.

## 🎥 Preparação para o Vídeo

### Checklist antes de gravar:
- [ ] Todos os 5 serviços rodando
- [ ] Testar todos os endpoints
- [ ] Verificar dados no banco
- [ ] Preparar exemplos de teste
- [ ] Verificar campo `environment` nas respostas
- [ ] Testar ambas instâncias do Currency e Order

### Roteiro sugerido (30-40 min):
1. **Introdução** (2 min): Apresentar o projeto e a equipe
2. **Arquitetura** (5 min): Explicar os 3 microsserviços e comunicação
3. **Código Currency Service** (5 min): Model, Repository, Service, Controller
4. **Código Product Service** (5 min): Comunicação com Currency
5. **Código Order Service** (8 min): Relacionamento 1:N, comunicação
6. **Banco de Dados** (5 min): Mostrar tabelas e Flyway
7. **Execução** (8 min): Iniciar serviços e testar endpoints
8. **Conclusão** (2 min): Conceitos aprendidos

## 📞 Suporte

Em caso de dúvidas:
1. Consulte o `README.md`
2. Consulte o `ARCHITECTURE.md`
3. Verifique os logs dos serviços
4. Consulte a documentação do Spring Boot
