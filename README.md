# Sistema de Gerenciamento de Estoque

Sistema simples de estoque via console, usando Java + SQLite (banco de dados em arquivo, sem precisar instalar servidor).

## Como abrir no IntelliJ

1. Abra o IntelliJ IDEA.
2. Na tela inicial, clique em **Open** (ou File > Open) e selecione a pasta `estoque` (a que contém o `pom.xml`).
3. O IntelliJ vai reconhecer que é um projeto **Maven** automaticamente. Pode aparecer um aviso "Maven projects need to be imported" — clique em **Load Maven Project** (ou no ícone do Maven na lateral direita e depois no ícone de "reload"/atualizar 🔄).
4. Aguarde o Maven baixar a dependência do SQLite (aparece uma barra de progresso embaixo).
5. Vá em `src/main/java/com/estoque/Main.java`, clique com o botão direito no arquivo e escolha **Run 'Main.main()'** (ou clique na seta verde ao lado do método `main`).

Na primeira execução, será criado automaticamente um arquivo `estoque.db` na raiz do projeto — é o seu banco de dados. Ele fica salvo entre uma execução e outra.

## Estrutura do projeto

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

## Requisitos

- Java 17 ou superior (Project Structure > SDK, se der erro de versão)
- Maven (já vem integrado no IntelliJ)

## Gerar o .jar executável (opcional)

No terminal do IntelliJ (View > Tool Windows > Terminal):

```
mvn clean package
```

Isso gera `target/sistema-estoque-1.0-SNAPSHOT-jar-with-dependencies.jar`, que pode ser executado com:

```
java -jar target/sistema-estoque-1.0-SNAPSHOT-jar-with-dependencies.jar
```
