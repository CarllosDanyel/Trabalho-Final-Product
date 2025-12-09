@echo off
echo ========================================
echo Testando Endpoints dos Microsservicos
echo ========================================

echo.
echo [1] Testando Currency Service (Porta 8001)...
curl http://localhost:8001/currency-service/100/USD/BRL
echo.

echo.
echo [2] Testando Currency Service (Porta 8002)...
curl http://localhost:8002/currency-service/100/USD/EUR
echo.

echo.
echo [3] Testando Product Service...
curl http://localhost:8100/product-service/1/BRL
echo.

echo.
echo [4] Testando Order Service (Porta 8200)...
curl http://localhost:8200/order-service/1/BRL
echo.

echo.
echo [5] Testando Order Service (Porta 8201)...
curl http://localhost:8201/order-service/2/EUR
echo.

echo.
echo ========================================
echo Testes concluidos!
echo ========================================
pause
