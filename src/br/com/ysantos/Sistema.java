package br.com.ysantos;

import java.util.ArrayList;
import java.util.List;

public class Sistema {

    public static void main(String[] args) {
        List<? super Carro> listaCarros = new ArrayList<>();

        listaCarros.add(new Civic(77752.0,2016,true,"Honda"));
        listaCarros.add(new Onix(90105.0,2023,true,"Chevrolet"));
        listaCarros.add(new Golf(151596.0,2017,true,"Volkswagen"));

        for(Object c : listaCarros){
            ((Carro) c).exibirDetalhes();
        }
    }

}
