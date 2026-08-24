package com.estoque;

import com.estoque.dao.ProdutoDAO;
import com.estoque.model.Produto;
import com.estoque.util.ConexaoBD;

import java.util.List;
import java.util.Scanner;

/**
 * Classe principal: exibe o menu no console e chama o DAO
 * de acordo com a opção escolhida pelo usuário.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ProdutoDAO produtoDAO = new ProdutoDAO();

    public static void main(String[] args) {
        // Garante que a tabela do banco existe antes de começar
        ConexaoBD.iniciarBanco();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarProduto();
                case 2 -> listarProdutos();
                case 3 -> buscarProduto();
                case 4 -> atualizarProduto();
                case 5 -> removerProduto();
                case 6 -> entradaSaidaEstoque();
                case 7 -> relatorioEstoqueBaixo();
                case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE ESTOQUE =====");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar todos os produtos");
        System.out.println("3 - Buscar produto por nome");
        System.out.println("4 - Atualizar produto");
        System.out.println("5 - Remover produto");
        System.out.println("6 - Entrada/Saída de estoque");
        System.out.println("7 - Relatório de estoque baixo");
        System.out.println("0 - Sair");
        System.out.println("================================================");
    }

    private static void cadastrarProduto() {
        System.out.println("\n--- Cadastro de Produto ---");
        String nome = lerTexto("Nome: ");
        String categoria = lerTexto("Categoria: ");
        int quantidade = lerInteiro("Quantidade inicial: ");
        double preco = lerDouble("Preço unitário (ex: 19.90): ");

        Produto produto = new Produto(nome, categoria, quantidade, preco);
        produtoDAO.inserir(produto);
    }

    private static void listarProdutos() {
        System.out.println("\n--- Lista de Produtos ---");
        List<Produto> produtos = produtoDAO.listarTodos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        double valorTotalGeral = 0;
        for (Produto p : produtos) {
            System.out.println(p);
            valorTotalGeral += p.getValorTotalEmEstoque();
        }
        System.out.printf("%nValor total em estoque: R$ %.2f%n", valorTotalGeral);
    }

    private static void buscarProduto() {
        String termo = lerTexto("\nDigite o nome (ou parte dele) para buscar: ");
        List<Produto> produtos = produtoDAO.buscarPorNome(termo);

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
        } else {
            produtos.forEach(System.out::println);
        }
    }

    private static void atualizarProduto() {
        int id = lerInteiro("\nDigite o ID do produto que deseja atualizar: ");
        Produto produto = produtoDAO.buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("Produto atual: " + produto);
        System.out.println("Digite os novos dados (deixe em branco para manter o valor atual):");

        String nome = lerTexto("Nome [" + produto.getNome() + "]: ");
        if (!nome.isBlank()) produto.setNome(nome);

        String categoria = lerTexto("Categoria [" + produto.getCategoria() + "]: ");
        if (!categoria.isBlank()) produto.setCategoria(categoria);

        String qtdTexto = lerTexto("Quantidade [" + produto.getQuantidade() + "]: ");
        if (!qtdTexto.isBlank()) produto.setQuantidade(Integer.parseInt(qtdTexto));

        String precoTexto = lerTexto("Preço [" + produto.getPrecoUnitario() + "]: ");
        if (!precoTexto.isBlank()) produto.setPrecoUnitario(Double.parseDouble(precoTexto));

        produtoDAO.atualizar(produto);
    }

    private static void removerProduto() {
        int id = lerInteiro("\nDigite o ID do produto que deseja remover: ");
        Produto produto = produtoDAO.buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("Produto: " + produto);
        String confirmacao = lerTexto("Tem certeza que deseja remover? (S/N): ");

        if (confirmacao.equalsIgnoreCase("S")) {
            boolean sucesso = produtoDAO.deletar(id);
            System.out.println(sucesso ? "Produto removido com sucesso!" : "Erro ao remover produto.");
        } else {
            System.out.println("Operação cancelada.");
        }
    }

    private static void entradaSaidaEstoque() {
        int id = lerInteiro("\nDigite o ID do produto: ");
        Produto produto = produtoDAO.buscarPorId(id);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("Produto: " + produto);
        System.out.println("1 - Entrada de estoque (adicionar)");
        System.out.println("2 - Saída de estoque (remover)");
        int tipo = lerInteiro("Escolha: ");

        int quantidade = lerInteiro("Quantidade: ");
        int delta = (tipo == 1) ? quantidade : -quantidade;

        boolean sucesso = produtoDAO.ajustarQuantidade(id, delta);
        if (sucesso) {
            System.out.println("Estoque atualizado com sucesso!");
        } else {
            System.out.println("Não foi possível atualizar (verifique se há estoque suficiente para a saída).");
        }
    }

    private static void relatorioEstoqueBaixo() {
        int limite = lerInteiro("\nMostrar produtos com quantidade menor ou igual a: ");
        List<Produto> produtos = produtoDAO.listarComEstoqueBaixo(limite);

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto com estoque baixo.");
        } else {
            System.out.println("--- Produtos com estoque baixo ---");
            produtos.forEach(System.out::println);
        }
    }

    // ---------- Métodos auxiliares de leitura (evitam erro se o usuário digitar algo inválido) ----------

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido (ex: 19.90).");
            }
        }
    }
}
