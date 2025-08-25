#!/bin/bash

echo ""
echo "=============================================="
echo "     Database Installer - Instalador"
echo "=============================================="
echo ""
echo "Iniciando o instalador de banco de dados..."
echo ""

java -jar target/Database-1.0-SNAPSHOT.jar

echo ""
echo "Instalador finalizado."
read -p "Pressione Enter para sair..."
