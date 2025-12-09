# 🔧 Solução de Erros Comuns

## ❌ Erro ao Iniciar Currency Service (Porta 8001)

### Possíveis Causas e Soluções:

### 1️⃣ MySQL não está rodando
**Erro:** `Communications link failure` ou `Connection refused`

**Solução:**
```bash
# Verificar se MySQL está rodando
# Windows: Abra Serviços (services.msc) e procure por MySQL
# Ou tente conectar:
mysql -u root -p
```

### 2️⃣ Bancos de dados não foram criados
**Erro:** `Unknown database 'currency_service'`

**Solução:**
```sql
-- Conecte ao MySQL e execute:
CREATE DATABASE IF NOT EXISTS currency_service;
CREATE DATABASE IF NOT EXISTS product_service;
CREATE DATABASE IF NOT EXISTS order_service;

-- Verificar se foram criados:
SHOW DATABASES;
```

### 3️⃣ Credenciais do MySQL incorretas
**Erro:** `Access denied for user 'root'@'localhost'`

**Solução:**
Edite o arquivo `currency-service/src/main/resources/application.properties`:
```properties
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
```

### 4️⃣ Porta 8001 já está em uso
**Erro:** `Port 8001 is already in use`

**Solução:**
```bash
# Windows - Verificar o que está usando a porta
netstat -ano | findstr :8001

# Matar o processo (substitua PID pelo número encontrado)
taskkill /PID <PID> /F

# Ou use outra porta
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8005"
```

### 5️⃣ Dependências Maven não foram baixadas
**Erro:** `Cannot resolve dependencies` ou `Plugin not found`

**Solução:**
```bash
# Limpar e reinstalar dependências
cd currency-service
mvn clean install

# Se persistir, limpe o cache do Maven
rmdir /s /q %USERPROFILE%\.m2\repository
mvn clean install
```

### 6️⃣ Java não está instalado ou versão incorreta
**Erro:** `JAVA_HOME not found` ou `Unsupported class file major version`

**Solução:**
```bash
# Verificar versão do Java (precisa ser 17+)
java -version

# Se não tiver Java 17+, baixe em:
# https://www.oracle.com/java/technologies/downloads/
```

### 7️⃣ Flyway não consegue executar migrations
**Erro:** `FlywayException` ou `Migration failed`

**Solução:**
```sql
-- Limpar histórico do Flyway e recriar banco
DROP DATABASE currency_service;
CREATE DATABASE currency_service;
```

## 🔍 Como Identificar o Erro

### Leia o log completo:
Quando executar `mvn spring-boot:run`, procure por:

1. **Erro de Conexão com Banco:**
```
Caused by: java.sql.SQLException: Access denied
Caused by: com.mysql.cj.jdbc.exceptions.CommunicationsException
```

2. **Erro de Porta:**
```
Web server failed to start. Port 8001 was already in use
```

3. **Erro de Dependências:**
```
Could not resolve dependencies for project
```

4. **Erro do Flyway:**
```
org.flywaydb.core.api.FlywayException
```

## ✅ Checklist Antes de Iniciar

- [ ] MySQL está rodando
- [ ] Bancos de dados foram criados
- [ ] Credenciais estão corretas no application.properties
- [ ] Java 17+ está instalado
- [ ] Maven está instalado
- [ ] Porta 8001 está livre
- [ ] Você está no diretório correto (currency-service)

## 🚀 Ordem Correta de Inicialização

1. **Primeiro:** Certifique-se que o MySQL está rodando
2. **Segundo:** Crie os bancos de dados
3. **Terceiro:** Inicie o currency-service (porta 8001)
4. **Aguarde:** Espere aparecer "Started CurrencyServiceApplication"
5. **Depois:** Inicie os outros serviços

## 📝 Teste Rápido

Após iniciar o currency-service, teste se está funcionando:

```bash
# No navegador ou curl:
curl http://localhost:8001/currency-service/100/USD/BRL
```

Se retornar JSON, está funcionando! ✅

## 🆘 Se Nada Funcionar

1. **Copie o erro completo** do terminal
2. **Verifique:**
   - MySQL está rodando?
   - Banco `currency_service` existe?
   - Você está na pasta `currency-service`?
   - Java 17+ instalado?

3. **Tente o modo debug:**
```bash
mvn spring-boot:run -X
```

## 💡 Dica Importante

**Sempre aguarde cada serviço inicializar completamente antes de iniciar o próximo!**

Procure por esta mensagem no log:
```
Started CurrencyServiceApplication in X.XXX seconds
```

Só depois inicie o próximo serviço.
