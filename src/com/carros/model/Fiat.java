package com.carros.model;

public class Fiat extends Carro{

    private Boolean temTurbo;

    public Fiat(String modelo, Integer ano, Double preco, String cor, Boolean temTurbo) {
        super(modelo, ano, preco, cor);
        this.temTurbo = temTurbo;
    }
    public String getMarca() {
        return "Fiat";
    }

    public void exibirFicha(){
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAno());
        System.out.println("Preço: R$ " + String.format("%.2f", getPreco()));
        System.out.println("Cor: " + getCor());
        System.out.println("Turbo: " + temTurbo);
    }

    public Boolean getTemTurbo() { return temTurbo; }
}
