package com.carros.model;

public class BMW extends Carro{

    private String serie;

    public BMW(String modelo, Integer ano, Double preco, String cor, String serie) {
        super(modelo, ano, preco, cor);
        this.serie = serie;
    }

    public String getMarca() {
        return "BMW";
    }

    public void exibirFicha() {
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAno());
        System.out.println("Preço: R$ " + String.format("%.2f", getPreco()));
        System.out.println("Cor: " + getCor());
        System.out.println("Série: " + serie);
    }

    public String getSerie() {return serie;}
}
