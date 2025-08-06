package br.com.ysantos;

public class Golf extends Carro{

    private String montadora;

    public Golf(Double precoFipe, int ano, Boolean ipvaPago,String montadora) {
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
