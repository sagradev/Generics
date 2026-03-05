package com.carros;

import com.carros.garage.Garragem;
import com.carros.model.BMW;
import com.carros.model.Carro;
import com.carros.model.Fiat;
import com.carros.model.Toyota;

public class Main {

    public static void main(String[] args) {
        Garragem<Carro> garagemGeral = new Garragem<>("Garagem Geral");

        garagemGeral.adicionar(new Toyota("Corolla",   2023, 145000.00, "Prata",  true));
        garagemGeral.adicionar(new Toyota("Hilux",     2022, 280000.00, "Branco", false));
        garagemGeral.adicionar(new BMW("320i",         2024, 320000.00, "Preto",  "Série 3"));
        garagemGeral.adicionar(new BMW("M5",           2024, 890000.00, "Azul",   "Série 5"));
        garagemGeral.adicionar(new Fiat("Pulse",       2023,  98000.00, "Vermelho", true));
        garagemGeral.adicionar(new Fiat("Strada",      2022,  75000.00, "Branco",  false));

        garagemGeral.listarTodos();

        System.out.println("\n══════════════════════════════════");
        System.out.println("  🏭 GARAGEM ESPECIALIZADA TOYOTA");
        System.out.println("══════════════════════════════════");

        Garragem<Toyota> garagemToyota = new Garragem<>("Concessionária Toyota");
        garagemToyota.adicionar(new Toyota("Yaris",  2023, 115000.00, "Cinza",  false));
        garagemToyota.adicionar(new Toyota("RAV4",   2024, 320000.00, "Preto",  true));
        garagemToyota.adicionar(new Toyota("Camry",  2024, 260000.00, "Branco", true));

        System.out.println("\n Toyota Hibridas:");
        garagemToyota.getCarros().stream().filter(Toyota::isTemHibrido).forEach(t -> System.out.println("   → " + t.getModelo() + " (" + t.getAno() + ")"));

        System.out.println("\n══════════════════════════════════");
        System.out.println("  📊 RELATÓRIOS DA GARAGEM GERAL");
        System.out.println("══════════════════════════════════");

        garagemGeral.maisValioso().ifPresent(c -> System.out.println("\n💎 Carro mais valioso: " + c));

        System.out.printf("\n💰 Valor total da garagem: R$ %.2f%n", garagemGeral.valorTotal());

        System.out.println("\n🔍 Carros da marca BMW:");
        garagemGeral.filtrarPorMarca("BMW").forEach(c -> System.out.println("   → " + c));

        System.out.println("\n📈 Ordenado por preço (menor → maior):");
        garagemGeral.ordenarPorPreco().forEach(c -> System.out.println("   → " + c));

        System.out.println("\n🔎 Buscando 'Pulse':");
        garagemGeral.buscarPorModelo("Pulse").ifPresentOrElse(c -> c.exibirFicha(), () -> System.out.println("   Não encontrado."));

        System.out.println();
        garagemGeral.remover("Strada");
        System.out.println("   Carros restantes: " + garagemGeral.tamanho());
    }

}
