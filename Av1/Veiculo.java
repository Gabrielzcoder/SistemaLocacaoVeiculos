package Marcelo.Av1;

public abstract class Veiculo implements Identicavel, Locavel{
    protected String placa;
    protected String modelo;
    protected double valorDiaria;
    protected boolean locado;
    //construtor
    public Veiculo(String placa, String modelo, double valorDiaria, boolean locado) {
        this.placa = placa;
        this.modelo = modelo;
        this.valorDiaria = valorDiaria;
        this.locado = locado;
    }
    @Override
    public String getPlaca() {
        return placa;
    }
    public String getModelo() {
        return modelo;
    }
    public double getValorDiaria() {
        return valorDiaria;
    }
    @Override
    public boolean isLocado() {
        return locado;
    }

    public void reajustarDiaria(double percentual) throws IllegalArgumentException {
        if (percentual <= 0) {
            throw new IllegalArgumentException("O valor percentual deve ser maior do que zero.");
        }
        valorDiaria = valorDiaria + (valorDiaria * (percentual/100));
    }

    public void alugar() throws IllegalStateException {
        if (locado == true) {
            throw new IllegalStateException("Esse veículo já está locado.");
        }
        this.locado = true;
        System.out.println("Veículo alugado: " + toString());
    }

    public void devolver() throws IllegalStateException {
        if (locado == false) {
            throw new IllegalStateException("Esse veículo não está locado, portanto não pode ser devolvido.");
        }
        this.locado = false;
    }

    @Override
    public double calcularValorAluguel(int dias) throws IllegalArgumentException {
        if (dias <= 0) {
            throw new IllegalArgumentException("O número de dias deve ser maior do que zero.");
        }
        return dias * valorDiaria;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format(
                "Placa: %s | " +
                "Modelo: %s | " +
                "Preço Diária: %.2f | " +
                "Está locado: %b",
                placa, modelo, valorDiaria, locado
        );
    }
}
