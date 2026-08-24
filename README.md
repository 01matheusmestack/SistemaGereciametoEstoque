# Sistema de Gerenciamento de Estoque

Sistema simples de estoque via console, usando Java + SQLite (banco de dados em arquivo, sem precisar instalar servidor).




 
```
estoque/
├── pom.xml                          -> dependências (SQLite JDBC)
└── src/main/java/com/estoque/
    ├── Main.java                    -> menu do console (ponto de entrada)
    ├── model/
    │   └── Produto.java             -> classe que representa um produto
    ├── dao/
    │   └── ProdutoDAO.java          -> todo o SQL (cadastrar, listar, atualizar, remover)
    └── util/
        └── ConexaoBD.java           -> conexão com o banco SQLite
```

## Funcionalidades

- Cadastrar produto (nome, categoria, quantidade, preço)
- Listar todos os produtos (com valor total em estoque)
- Buscar produto por nome
- Atualizar dados de um produto
- Remover produto
- Entrada/saída de estoque (sem deixar ficar negativo)
- Relatório de produtos com estoque baixo


```
mvn clean package
```

Isso gera `target/sistema-estoque-1.0-SNAPSHOT-jar-with-dependencies.jar`, que pode ser executado com:

```
java -jar target/sistema-estoque-1.0-SNAPSHOT-jar-with-dependencies.jar
```
