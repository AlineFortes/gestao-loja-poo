import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Produto> produtos = new ArrayList<>();
    private static List<Cliente> clientes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== SISTEMA DE GESTÃO DE LOJA =====");
            System.out.println("1. Criar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Criar Cliente");
            System.out.println("4. Listar Clientes");
            System.out.println("5. Criar Pedido");
            System.out.println("6. Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> criarProduto();
                case 2 -> listarProdutos();
                case 3 -> criarCliente();
                case 4 -> listarClientes();
                case 5 -> criarPedido();
                case 6 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 6);
    }

    private static void criarProduto() {
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        System.out.print("Stock inicial: ");
        int stock = scanner.nextInt();
        scanner.nextLine();
        try {
            Produto p = new Produto(nome, preco, stock);
            produtos.add(p);
            System.out.println("Produto criado: " + p);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        System.out.println("\n--- PRODUTOS ---");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println((i+1) + ". " + produtos.get(i));
        }
    }

    private static void criarCliente() {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.print("Tipo (1-Regular / 2-VIP): ");
        int tipo = scanner.nextInt();
        scanner.nextLine();
        Cliente cliente;
        if (tipo == 2) {
            System.out.print("Percentual de desconto (ex: 10 para 10%): ");
            double desconto = scanner.nextDouble();
            scanner.nextLine();
            cliente = new ClienteVip(nome, desconto);
        } else {
            cliente = new ClienteRegular(nome);
        }
        clientes.add(cliente);
        System.out.println("Cliente criado: " + cliente);
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        System.out.println("\n--- CLIENTES ---");
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    private static void criarPedido() {
        if (clientes.isEmpty() || produtos.isEmpty()) {
            System.out.println("É necessário ter pelo menos um cliente e um produto.");
            return;
        }
        System.out.println("Selecione o cliente (ID):");
        for (Cliente c : clientes) {
            System.out.println(c);
        }
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Cliente cliente = clientes.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        Pedido pedido = new Pedido(cliente);
        boolean adicionando = true;
        while (adicionando) {
            System.out.println("\n--- Adicionar produto ao pedido ---");
            listarProdutos();
            System.out.print("Escolha o número do produto (0 para finalizar): ");
            int idx = scanner.nextInt();
            if (idx == 0) break;
            if (idx < 1 || idx > produtos.size()) {
                System.out.println("Produto inválido.");
                continue;
            }
            Produto p = produtos.get(idx-1);
            System.out.print("Quantidade: ");
            int qtd = scanner.nextInt();
            if (pedido.adicionarProduto(p, qtd)) {
                System.out.println("Produto adicionado.");
            } else {
                System.out.println("Falha ao adicionar produto.");
            }
        }

        if (pedido.calcularValorTotal() == 0) {
            System.out.println("Pedido vazio não será registrado.");
            return;
        }

        // Menu de opções para o pedido atual
        int op;
        do {
            pedido.exibirResumo();
            System.out.println("\nOpções do pedido:");
            System.out.println("1. Remover produto");
            System.out.println("2. Atualizar quantidade de produto");
            System.out.println("3. Finalizar pedido");
            System.out.print("Escolha: ");
            op = scanner.nextInt();
            switch (op) {
                case 1 -> {
                    listarProdutos();
                    System.out.print("Número do produto a remover: ");
                    int idxRem = scanner.nextInt();
                    if (idxRem >= 1 && idxRem <= produtos.size()) {
                        System.out.print("Quantidade a remover: ");
                        int qtdRem = scanner.nextInt();
                        pedido.removerProduto(produtos.get(idxRem-1), qtdRem);
                    }
                }
                case 2 -> {
                    listarProdutos();
                    System.out.print("Número do produto: ");
                    int idxUp = scanner.nextInt();
                    if (idxUp >= 1 && idxUp <= produtos.size()) {
                        System.out.print("Nova quantidade: ");
                        int novaQtd = scanner.nextInt();
                        pedido.atualizarQuantidade(produtos.get(idxUp-1), novaQtd);
                    }
                }
                case 3 -> System.out.println("Pedido finalizado.");
                default -> System.out.println("Opção inválida.");
            }
        } while (op != 3);

        System.out.println("\n=== PEDIDO CONCLUÍDO ===");
        pedido.exibirResumo();
    }
}