package com.carros.model;

public abstract class Carro {

    private String modelo;
    private Integer ano;
    private Double preco;
    private String cor;

    public Carro(String modelo, Integer ano, Double preco, String cor) {
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
        this.cor = cor;
    }

    public abstract String getMarca();

    public abstract void exibirFicha();

    public void ligar() {
        System.out.println("🔑 " + getMarca() + " " + modelo + " ligado!");
    }

    public String getModelo() {
        return modelo;
    }

    public Integer getAno() {
        return ano;
    }

    public Double getPreco() {
        return preco;
    }

    public String getCor() {
        return cor;
    }

    @Override
    public String toString() {
        return getMarca() + " " + modelo + " (" + ano + ") - R$ " + String.format("%.2f", preco);
    }
}

