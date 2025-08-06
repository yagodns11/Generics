package br.com.ysantos;

public class Civic extends Carro{

    private String montadora;

    public Civic(Double precoFipe, int ano, Boolean ipvaPago,String montadora) {
        super(precoFipe, ano, ipvaPago);
        this.montadora = montadora;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(getAno());
        System.out.println(getPrecoFipe());
        System.out.println(getIpvaPago());
        System.out.println(montadora);
    }
}
