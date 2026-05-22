package model;

public abstract class Cliente {
    private String nome;
    private int id;
    private static int contadorId = 1;

    public Cliente(String nome) {
        this.nome = nome;
        this.id = contadorId++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    // Método abstrato para desconto – será implementado nas subclasses
    public abstract double aplicarDesconto(double valorTotal);

    @Override
    public String toString() {
        return String.format("[ID:%d] %s", id, nome);
    }
}