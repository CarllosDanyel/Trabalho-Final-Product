@echo off
echo ========================================
echo Iniciando Microsservicos E-Commerce
echo ========================================

echo.
echo [1/5] Iniciando currency-service (Porta 8001)...
start cmd /k "cd currency-service && mvn spring-boot:run"
timeout /t 15

echo.
echo [2/5] Iniciando currency-service (Porta 8002)...
start cmd /k "cd currency-service && mvn spring-boot:run -Dspring-boot.run.arguments=\"--server.port=8002\""
timeout /t 15

echo.
echo [3/5] Iniciando product-service (Porta 8100)...
start cmd /k "cd product-service && mvn spring-boot:run"
timeout /t 15

echo.
echo [4/5] Iniciando order-service (Porta 8200)...
start cmd /k "cd order-service && mvn spring-boot:run"
timeout /t 15

echo.
echo [5/5] Iniciando order-service (Porta 8201)...
start cmd /k "cd order-service && mvn spring-boot:run -Dspring-boot.run.arguments=\"--server.port=8201\""

echo.
echo ========================================
echo Todos os servicos foram iniciados!
echo ========================================
echo.
echo Currency Service: http://localhost:8001 e http://localhost:8002
echo Product Service:  http://localhost:8100
echo Order Service:    http://localhost:8200 e http://localhost:8201
echo.
pause
