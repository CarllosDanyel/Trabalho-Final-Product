-- Script para criar os bancos de dados necessários
-- Execute este script no MySQL antes de iniciar os microsserviços

-- Criando banco de dados do serviço de moedas
CREATE DATABASE IF NOT EXISTS currency_service;

-- Criando banco de dados do serviço de produtos
CREATE DATABASE IF NOT EXISTS product_service;

-- Criando banco de dados do serviço de pedidos
CREATE DATABASE IF NOT EXISTS order_service;

-- Verificar bancos criados
SHOW DATABASES;

-- Mensagem de sucesso
SELECT 'Bancos de dados criados com sucesso!' AS Status;
