package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Produto> produtos;
    private List<Integer> quantidades; // quantidade de cada produto na mesma ordem

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.produtos = new ArrayList<>();
        this.quantidades = new ArrayList<>();
    }

    // Adicionar produto ao pedido (valida stock)
    public boolean adicionarProduto(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return false;
        }
        if (produto.getQuantidadeStock() < quantidade) {
            System.out.println("Stock insuficiente para " + produto.getNome());
            return false;
        }
        // Verifica se o produto já está no pedido – atualiza a quantidade
        int index = produtos.indexOf(produto);
        if (index != -1) {
            int novaQtd = quantidades.get(index) + quantidade;
            quantidades.set(index, novaQtd);
        } else {
            produtos.add(produto);
            quantidades.add(quantidade);
        }
        // Reserva o stock (não efetiva a venda ainda)
        produto.atualizarStock(-quantidade);
        return true;
    }

    // Remover produto do pedido (devolve stock)
    public boolean removerProduto(Produto produto, int quantidade) {
        int index = produtos.indexOf(produto);
        if (index == -1) {
            System.out.println("Produto não encontrado no pedido.");
            return false;
        }
        int qtdAtual = quantidades.get(index);
        if (quantidade > qtdAtual) {
            System.out.println("Quantidade a remover excede a do pedido.");
            return false;
        }
        int novaQtd = qtdAtual - quantidade;
        if (novaQtd == 0) {
            produtos.remove(index);
            quantidades.remove(index);
        } else {
            quantidades.set(index, novaQtd);
        }
        // Devolve ao stock
        produto.atualizarStock(quantidade);
        return true;
    }

    // Atualizar quantidade de um produto no pedido
    public boolean atualizarQuantidade(Produto produto, int novaQuantidade) {
        int index = produtos.indexOf(produto);
        if (index == -1) {
            System.out.println("Produto não está no pedido.");
            return false;
        }
        int qtdAntiga = quantidades.get(index);
        int diferenca = novaQuantidade - qtdAntiga;
        if (diferenca > 0 && produto.getQuantidadeStock() < diferenca) {
            System.out.println("Stock insuficiente para aumentar a quantidade.");
            return false;
        }
        produto.atualizarStock(-diferenca);
        quantidades.set(index, novaQuantidade);
        if (novaQuantidade == 0) {
            produtos.remove(index);
            quantidades.remove(index);
        }
        return true;
    }

    // Calcular valor total do pedido (já com desconto do cliente)
    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < produtos.size(); i++) {
            total += produtos.get(i).getPreco() * quantidades.get(i);
        }
        return cliente.aplicarDesconto(total);
    }

    // Exibir resumo do pedido
    public void exibirResumo() {
        System.out.println("\n--- RESUMO DO PEDIDO ---");
        System.out.println("Cliente: " + cliente);
        System.out.println("Produtos:");
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            int qtd = quantidades.get(i);
            double subtotal = p.getPreco() * qtd;
            System.out.printf("  %s x%d = %.2f€\n", p.getNome(), qtd, subtotal);
        }
        double total = calcularValorTotal();
        double descontoAplicado = 0;
        if (cliente instanceof ClienteVip) {
            descontoAplicado = 100 - ((ClienteVip) cliente).getPercentualDesconto();
        }
        if (descontoAplicado > 0)
            System.out.printf("Desconto aplicado: %.0f%%\n", descontoAplicado);
        System.out.printf("TOTAL DO PEDIDO: %.2f€\n", total);
    }
}