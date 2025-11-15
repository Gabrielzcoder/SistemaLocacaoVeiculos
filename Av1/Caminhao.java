package Marcelo.Av1;

public class Caminhao extends VeiculoMotorizado{
    protected double capacidadeToneladas;
    //construtor
    public Caminhao(String placa, String modelo, double valorDiaria, boolean locado, int ano, double capacidadeToneladas) {
        super(placa, modelo, valorDiaria, locado, ano);
        this.capacidadeToneladas = capacidadeToneladas;
    }

    public double getCapacidadeToneladas() {
        return capacidadeToneladas;
    }

    @Override
    public String getTipo() {
        return "Caminhão";
    }

    @Override
    public String toString() {
        return String.format(
                "Placa: %s | " +
                "Modelo: %s | " +
                "Preço Diária: %.2f | " +
                "Está locado: %b | " +
                "Número de portas: %d | " +
                "Capacidade de carga(em Toneladas): %.2f",
                placa, modelo, valorDiaria, locado, ano, capacidadeToneladas
        );
    }
}
