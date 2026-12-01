import java.util.ArrayList;
import java.util.List;

public class Revendedora {

    private List<Carro> carros;

    public Revendedora() {
        carros = new ArrayList<>();
    }

    public void adicionaCarro(Carro c) {
        carros.add(c);
    }

    public List<Carro> achaCarroPlaca(String placa) {
        List<Carro> carroPlaca = new ArrayList<>();
        for (Carro c : carros) {
            if (c.getPlaca().equalsIgnoreCase(placa)) {
                carroPlaca.add(c);
            } else {

                return null;
            }
        }
        return carroPlaca;
    }

    public Carro carroMaisCaroAno(int ano) {
        Carro carroMaisCaro = null;
        double maisCaro = Double.MIN_VALUE;

        for (Carro c : carros) {
            if (ano == c.getAno() && c.getPreco() > maisCaro) {
                carroMaisCaro = c;
                maisCaro = c.getPreco();
            }

        }
        return carroMaisCaro;
    }

    public List<Carro> todosCarros(String marca, double min, double max) {
        List<Carro> todosCarros = new ArrayList<>();
        for (Carro c : carros) {
            if (c.getMarca().equalsIgnoreCase(marca) && c.getPreco() > min && c.getPreco() < max) {
                todosCarros.add(c);
            }
        }
        return todosCarros;
    }
}



