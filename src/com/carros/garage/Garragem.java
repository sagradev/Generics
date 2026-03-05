package com.carros.garage;

import com.carros.model.Carro;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Garragem <t extends Carro> {

    private final String nomeGaragem;
    private  final List<t> carros = new ArrayList<>();

    public Garragem(String nomeGaragem) {
        this.nomeGaragem = nomeGaragem;
    }

    public void adicionar(t carro) {
        carros.add(carro);
        System.out.println("✅" + carro + " adicionado à garagem " + nomeGaragem);
    }

    public Boolean remover(String modelo) {
       Boolean removido = carros.removeIf(c -> c.getModelo().equalsIgnoreCase(modelo));
        if (removido) {
            System.out.println("✅ Carro modelo " + modelo + " removido da garagem " + nomeGaragem);
        } else {
            System.out.println("❌ Carro modelo " + modelo + " não encontrado na garagem " + nomeGaragem);
        }
        return removido;
    }

    public Optional<t> buscarPorModelo(String modelo) {
        return  carros.stream().filter(c -> c.getModelo().equalsIgnoreCase(modelo)).findFirst();
    }

    public List<t> ordenarPorPreco() {
        return carros.stream().sorted(Comparator.comparingDouble(Carro::getPreco)).collect(Collectors.toList());
    }

    public List<t> filtrarPorMarca(String marca) {
        return carros.stream().filter(c -> c.getMarca().equalsIgnoreCase(marca)).collect(Collectors.toList());
    }

    public Optional<t> maisValioso() {
        return carros.stream().max(Comparator.comparingDouble(Carro::getPreco));
    }

    public Double valorTotal() {
        return carros.stream().mapToDouble(Carro::getPreco).sum();
    }

    public void listarTodos(){
        System.out.println("\n══════════════════════════════════");
        System.out.println("  🏠 GARAGEM: " + nomeGaragem);
        System.out.println("  Total de carros: " + carros.size());
        System.out.println("══════════════════════════════════");

        if(carros.isEmpty()){
            System.out.println("Nenhum carro na garagem.");
        }else {
            carros.forEach(Carro::exibirFicha);
        }
    }

    public Integer tamanho(){
        return carros.size();
    }
    public List<t> getCarros(){
        return new ArrayList<>(carros);
    }
    public String getNome(){
        return nomeGaragem;
    }
}
