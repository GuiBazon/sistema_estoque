package com.estoque;

import java.util.List;

public class Main {
    // Instancia o DAO uma vez para usar no programa todo
    private static ProdutoDAO dao = new ProdutoDAO();

    public static void main(String[] args) {
        ConexaoDB.criarTabela(); 

        while (true) {
            exibirMenu();
            int opcao = InputHelper.lerInteiro("Opção: ");

            switch (opcao) {
                case 1: cadastrar(); break;
                case 2: listar(); break;
                case 3: atualizar(); break;
                case 4: deletar(); break;
                case 5: 
                    System.out.println("Saindo do sistema...");
                    return;
                default: 
                    System.out.println("Opção inválida!");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n--- ESTOQUE ---");
        System.out.println("1. Cadastrar Produto");
        System.out.println("2. Listar Produtos");
        System.out.println("3. Atualizar Produto");
        System.out.println("4. Deletar Produto");
        System.out.println("5. Sair");
    }

    private static void cadastrar() {
        System.out.println("\n--- Novo Cadastro ---");
        String nome = InputHelper.lerTexto("Nome: ");
        double preco = InputHelper.lerDouble("Preço: ");
        int qtd = InputHelper.lerInteiro("Quantidade: ");

        Produto p = new Produto(nome, preco, qtd);
        dao.salvar(p);
    }

    private static void listar() {
        System.out.println("\n--- Lista de Produtos ---");
        List<Produto> lista = dao.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (Produto p : lista) {
                System.out.println(p);
            }
        }
    }

    private static void atualizar() {
        System.out.println("\n--- Editar Produto ---");
        int id = InputHelper.lerInteiro("Digite o ID do produto: ");

        // VALIDAÇÃO 1: O produto existe?
        Produto existente = dao.buscarPorId(id);
        if (existente == null) {
            System.out.println("Erro: Produto com ID " + id + " não encontrado.");
            return; // Sai do método e volta pro menu
        }

        System.out.println("Editando: " + existente.getNome());
        System.out.println("(Deixe em branco para manter o valor atual)");

        // Se der Enter vazio, mantém o valor antigo
        String novoNome = InputHelper.lerTexto("Novo Nome [" + existente.getNome() + "]: ");
        if (novoNome.isEmpty()) novoNome = existente.getNome();

        // Para simplificar numeros, vamos pedir o valor de novo obrigatoriamente
        double novoPreco = InputHelper.lerDouble("Novo Preço: ");
        int novaQtd = InputHelper.lerInteiro("Nova Quantidade: ");

        Produto atualizado = new Produto(id, novoNome, novoPreco, novaQtd);
        dao.atualizar(atualizado);
    }

    private static void deletar() {
        System.out.println("\n--- Excluir Produto ---");
        int id = InputHelper.lerInteiro("Digite o ID para excluir: ");

        // Verifica antes de tentar apagar
        Produto p = dao.buscarPorId(id);
        if (p == null) {
            System.out.println("Erro: Produto não encontrado.");
            return;
        }

        System.out.println("Tem certeza que deseja apagar '" + p.getNome() + "'?");
        String confirma = InputHelper.lerTexto("Digite 'S' para confirmar: ");

        if (confirma.equalsIgnoreCase("S")) {
            dao.deletar(id);
        } else {
            System.out.println("Operação cancelada.");
        }
    }
}