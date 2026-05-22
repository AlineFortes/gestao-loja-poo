package model;

public class ClienteVip extends Cliente {
    private double percentualDesconto;

    public ClienteVip(String nome, double percentualDesconto) {
        super(nome);
        this.percentualDesconto = percentualDesconto;
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    public void setPercentualDesconto(double percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }

    @Override
    public double aplicarDesconto(double valorTotal) {
        return valorTotal * (1 - percentualDesconto / 100);
    }
}