package Marcelo.Av1;

public class Carro extends VeiculoMotorizado{
    protected int quantidadePortas;

    public Carro(String placa, String modelo, double valorDiaria, boolean locado, int ano, int quantidadePortas) {
        super(placa, modelo, valorDiaria, locado, ano);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    @Override
    public String getTipo() {
        return "Carro";
    }

    @Override
    public String toString() {
        return String.format(
                "Placa: %s | " +
                "Modelo: %s | " +
                "Preço Diária: %.2f | " +
                "Está locado: %b | " +
                "Número de portas: %d | " +
                "Ano: %d",
                placa, modelo, valorDiaria, locado, ano, quantidadePortas
        );
    }
}
