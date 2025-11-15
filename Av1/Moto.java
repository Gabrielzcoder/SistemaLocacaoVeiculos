package Marcelo.Av1;

public class Moto extends VeiculoMotorizado{
    protected int cilindradas;
    //construtor
    public Moto(String placa, String modelo, double valorDiaria, boolean locado, int ano, int cilindradas) {
        super(placa, modelo, valorDiaria, locado, ano);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }

    @Override
    public String toString() {
        return String.format(
                "Placa: %s | " +
                "Modelo: %s | " +
                "Preço Diária: %.2f | " +
                "Está locado: %b | " +
                "Número de portas: %d | " +
                "Cilindradas: %d",
            placa, modelo, valorDiaria, locado, ano, cilindradas
        );
    }
}
