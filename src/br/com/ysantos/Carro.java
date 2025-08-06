package br.com.ysantos;

public abstract class Carro<T> {

    private Double precoFipe;
    private int ano;
    private Boolean ipvaPago;

    public Carro(Double precoFipe,int ano,Boolean ipvaPago){
        this.precoFipe = precoFipe;
        this.ano = ano;
        this.ipvaPago = ipvaPago;
    }

    public abstract void exibirDetalhes();

    public Double getPrecoFipe() {
        return precoFipe;
    }

    public int getAno() {
        return ano;
    }

    public Boolean getIpvaPago() {
        return ipvaPago;
    }
}


