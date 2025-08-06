package br.com.ysantos;

public class Onix extends Carro{

    private String montadora;

    public Onix(Double precoFipe, int ano, Boolean ipvaPago,String montadora) {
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
