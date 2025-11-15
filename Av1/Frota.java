package Marcelo.Av1;
import java.util.*;

public class Frota<T extends Veiculo> {
    private List<T> veiculos = new ArrayList<>();

    public void adicionar(T veiculo) {
        veiculos.add(veiculo);
    }

    public List<T> getVeiculos() {
        return veiculos;
    }

    public void exibirTodos() {
        veiculos.forEach((v) -> System.out.println(v));
    }

    public T buscarMaisCaro() {
        T maisCaro = veiculos.getFirst();
        for(int i = 1; i < veiculos.size(); i++) {
            if(maisCaro.getValorDiaria() < veiculos.get(i).getValorDiaria()) {
                maisCaro = veiculos.get(i);
            }
        }
        return maisCaro;
    }

    public T buscarMaisBarato() {
        T maisBarato = veiculos.getFirst();
        for(int i = 1; i < veiculos.size(); i++) {
            if(maisBarato.getValorDiaria() > veiculos.get(i).getValorDiaria()) {
                maisBarato = veiculos.get(i);
            }
        }
        return maisBarato;
    }
}
