import java.time.LocalDate;

public class avaliacao {
    public static void main(String[] args) {
        Carro c1 = new Carro("Volkswagen","Gol", "FTX2A45", 2010, 21.000, LocalDate.of(2025,3,14));
        Carro c2 = new Carro("Chevrolet","Onix","JKM9B12",2015, 38.000, LocalDate.of(2025,11,29));
        Carro c3 = new Carro("Honda","Civic", "LPR4C67", 2010, 34.000, LocalDate.of(2024,6,7));
        Carro c4 = new Carro("Chevrolet", "Cruze", "QWE7D89", 2019, 79.000, LocalDate.of(2026,1,18));
        Carro c5 = new Carro("Volkswagen", "Polo", "ZTR1F23", 2019, 58.000, LocalDate.of(2025,8,25));

        Revendedora loja = new Revendedora();
        loja.adicionaCarro(c1);
        loja.adicionaCarro(c2);
        loja.adicionaCarro(c3);
        loja.adicionaCarro(c4);
        loja.adicionaCarro(c5);

        System.out.println(loja.achaCarroPlaca("LPR4C67"));
        System.out.println(loja.carroMaisCaroAno(2019));
        System.out.println(c1.calculaDepreciacao(79.000, 2030));


    }

}
