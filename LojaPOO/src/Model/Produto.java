package model;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeStock;

    public Produto(String nome, double preco, int quantidadeStock) {
        this.nome = nome;
        this.preco = preco;
        setQuantidadeStock(quantidadeStock); // validação
    }

    // Getters e Setters com validação
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome inválido");
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0)
            throw new IllegalArgumentException("Preço não pode ser negativo");
        this.preco = preco;
    }

    public int getQuantidadeStock() {
        return quantidadeStock;
    }

    public void setQuantidadeStock(int quantidadeStock) {
        if (quantidadeStock < 0)
            throw new IllegalArgumentException("Stock não pode ser negativo");
        this.quantidadeStock = quantidadeStock;
    }

    // Atualizar stock (adicionar ou remover)
    public void atualizarStock(int quantidade) {
        if (quantidade + quantidadeStock < 0)
            throw new IllegalArgumentException("Stock insuficiente");
        this.quantidadeStock += quantidade;
    }

    // Calcular valor total em stock
    public double calcularValorTotalStock() {
        return preco * quantidadeStock;
    }

    @Override
    public String toString() {
        return String.format("%s - Preço: %.2f€ - Stock: %d", nome, preco, quantidadeStock);
    }
}