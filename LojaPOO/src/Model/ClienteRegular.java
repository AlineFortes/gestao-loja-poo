package model;

public class ClienteRegular extends Cliente {
    public ClienteRegular(String nome) {
        super(nome);
    }

    @Override
    public double aplicarDesconto(double valorTotal) {
        return valorTotal; // sem desconto
    }
}