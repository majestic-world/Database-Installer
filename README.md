# Database Installer

Instalador de banco de dados moderno desenvolvido em Java 17 com interface gráfica Swing. Automatiza a execução de scripts SQL de forma sequencial e confiável.

<img src="assets/print.png" alt="">

## 🚀 Tecnologias

- **Java 17** - Linguagem principal
- **Maven** - Build e dependências  
- **Swing + FlatLaf** - Interface gráfica moderna
- **MySQL/MariaDB** - Bancos suportados

## 📦 Compilação

```bash
mvn package
```

## ▶️ Execução

```bash
java -jar target/Database-1.0-SNAPSHOT.jar
```

## 📁 Estrutura

```
Database/
├── sql/           # Seus arquivos .sql aqui
│   ├── 01_tables.sql
│   ├── 02_data.sql
│   └── ...
└── target/
    └── Database-1.0-SNAPSHOT.jar
```

## 🎯 Como Usar

1. **Prepare os Scripts** - Coloque arquivos `.sql` na pasta `sql/`
2. **Configure Conexão** - Informe dados do MySQL/MariaDB
3. **Teste Conexão** - Valide as credenciais
4. **Execute Instalação** - Monitore o progresso em tempo real

## ✨ Funcionalidades

- ✅ Criação automática de database
- ✅ Suporte a procedures e functions
- ✅ Tratamento inteligente de erros
- ✅ Interface moderna com tema escuro
- ✅ Logs detalhados e barra de progresso
- ✅ Performance otimizada para muitos arquivos

---

**by Majestic World Studio** 🌟