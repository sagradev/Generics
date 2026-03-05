package com.carros.model;

public class Toyota extends Carro{

    private Boolean temHibirdo;

    public Toyota(String modelo, Integer ano, Double preco, String cor, Boolean temHibirdo) {
        super(modelo, ano, preco, cor);
        this.temHibirdo = temHibirdo;
    }

    public String getMarca() {
        return "Toyota";
    }

    public void exibirFicha() {
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAno());
        System.out.println("Preço: R$ " + String.format("%.2f", getPreco()));
        System.out.println("Cor: " + getCor());
        System.out.println("Híbrido: " + (temHibirdo ? "Sim" : "Não"));
    }

    public Boolean isTemHibrido() { return temHibirdo; }
}
