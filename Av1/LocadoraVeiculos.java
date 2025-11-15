package Marcelo.Av1;
import java.util.*;

public class LocadoraVeiculos {
    public static void main(String[] args) {
        // Cria uma frota genérica de veículos
        Frota<Veiculo> frota = new Frota<>();

        // ======================================================
        // INSERÇÃO DOS 15 VEÍCULOS
        // 8 CARROS
        // ======================================================
        frota.adicionar(new Carro("AAA-1111", "Gol", 120.0, false, 2018, 4));
        frota.adicionar(new Carro("BBB-2222", "Onix", 150.0, true, 2020, 4));
        frota.adicionar(new Carro("CCC-3333", "Corolla", 220.0, false, 2019, 4));
        frota.adicionar(new Carro("DDD-4444", "HB20", 130.0, false, 2021, 4));
        frota.adicionar(new Carro("EEE-5555", "Civic", 230.0, true, 2022, 4));
        frota.adicionar(new Carro("FFF-6666", "Fiesta", 110.0, false, 2017, 4));
        frota.adicionar(new Carro("GGG-7777", "Sandero", 125.0, false, 2018, 4));
        frota.adicionar(new Carro("HHH-8888", "Argo", 140.0, true, 2021, 4));


        // 3 MOTOS
        frota.adicionar(new Moto("III-9999", "CG 160", 80.0, false, 2019, 160));
        frota.adicionar(new Moto("JJJ-0001", "Fazer 250", 100.0, true, 2020, 250));
        frota.adicionar(new Moto("KKK-0002", "XRE 300", 130.0, false, 2021, 300));


        // 4 CAMINHÕES
        frota.adicionar(new Caminhao("LLL-0003", "Cargo 2429", 400.0, false, 2018, 13.0));
        frota.adicionar(new Caminhao("MMM-0004", "Atego 2428", 420.0, true, 2019, 14.0));
        frota.adicionar(new Caminhao("NNN-0005", "VM 270", 450.0, false, 2020, 15.0));
        frota.adicionar(new Caminhao("OOO-0006", "Constellation 24.280", 470.0, false, 2021, 16.0));


        try {
            // ======================================================
            // APRESENTAR SOMENTE OS CARROS (LAMBDA + FILTER)
            // ======================================================
            System.out.println("============Lista Carros============");
            List<Veiculo> carros = frota.getVeiculos().stream().filter((carro) -> carro.getTipo().equals("Carro")).toList();
            for(Veiculo carro: carros) {
                System.out.println(carro.getModelo());
            }
            System.out.println("============Fim da Lista Carros============");
            // ======================================================
            // APRESENTAR O MAIS CARO E O MAIS BARATO
            // ======================================================
            System.out.println("============Mais Caro e Mais Barato============");
            System.out.println("Veículo mais caro: " + frota.buscarMaisCaro());
            System.out.println("Veículo mais barato: " + frota.buscarMaisBarato());
            System.out.println("============Fim Mais Caro e Mais Barato============");
            // ======================================================
            // APRESENTAR TODOS OS VEÍCULOS
            // (usa lambda simples em Frota.exibirTodos)
            // ======================================================
            System.out.println("============Toda Frota============");
            frota.exibirTodos();
            System.out.println("============Fim Toda Frota============");
            // ======================================================
            // AUMENTAR EM 20% O VALOR DOS CAMINHÕES
            // ======================================================
            for(Veiculo veiculo : frota.getVeiculos()) {
                if(veiculo.getTipo().equals("Caminhão")) {
                    veiculo.reajustarDiaria(20);
                }
            }
            // ======================================================
            // APRESENTAR SOMENTE OS CAMINHÕES APÓS A ALTERAÇÃO
            // ======================================================
            List<Veiculo> caminhoes = frota.getVeiculos().stream().filter((caminhao) -> caminhao.getTipo().equals("Caminhão")).toList();
            System.out.println("============Lista Caminhões============");
            for(Veiculo caminhao: caminhoes) {
                System.out.println(caminhao.getModelo() + " | Preço  Diária: R$" + caminhao.getValorDiaria());
            }
            System.out.println("============Fim Lista Caminhões============");
            // ======================================================
            // APRESENTAR OS VEÍCULOS NÃO LOCADOS
            // ======================================================]
            System.out.println("============Lista Não Locados============");
            List<Veiculo> naoLocados = frota.getVeiculos().stream().filter((veiculo) -> veiculo.isLocado() == false).toList();
            for(Veiculo nl: naoLocados) {
                System.out.println(nl.getModelo());
            }
            System.out.println("============Fim Lista Não Locados============");
            // ======================================================
            // APRESENTAR AS MOTOS LOCADAS
            // ======================================================
            System.out.println("============Lista Motos Locadas============");
            for(Veiculo moto : frota.getVeiculos()) {
                if (moto.isLocado() && moto.getTipo().equals("Moto")) {
                    System.out.println(moto.getModelo());
                }
            }
            System.out.println("============Fim Lista Motos Locadas============");

            // ======================================================
            // EXEMPLO DE USO DAS FUNCIONALIDADES DE LOCAVEL
            // (alugar, devolver, calcular valor)
            // ======================================================
            // Cálculo de valor de aluguel (pode lançar IllegalArgumentException)
            frota.getVeiculos().get(2).alugar();
            System.out.println(frota.getVeiculos().get(2));

            // Tentar alugar (pode lançar IllegalStateException se já estiver locado)
            frota.getVeiculos().get(2).devolver();
            System.out.println(frota.getVeiculos().get(2));

            // Tentar devolver (pode lançar IllegalStateException se não estiver locado)
            System.out.println("Valor Total: " + frota.getVeiculos().get(2).calcularValorAluguel(14));

        }catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
