import java.time.LocalDate;

public class Carro {

    private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private double preco;
    private LocalDate dataAquisicao;

    public Carro(String marca, String modelo, String placa, int ano, double preco, LocalDate dataAquisicao) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.preco = preco;
        this.dataAquisicao = dataAquisicao;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("Marca inválida.");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("Modelo inválido.");
        }
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("Placa inválida.");
        }
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano <= 0) {
            throw new IllegalArgumentException("Ano inválido.");
        }
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("Preço inválido.");
        }
        this.preco = preco;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        if (dataAquisicao.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data informada é inválida.");
        }
        this.dataAquisicao = dataAquisicao;
    }

    public double calculaDepreciacao(double preco, int ano) {
//
//        if (anoAtual.isBefore(LocalDate.now()) || anoAtual.equals(LocalDate.now())) {
//            throw new IllegalArgumentException("Ano informado inválido.");
//        }
        double taxa;
        if (ano < 2016) {
            taxa = 0.07;
        } else {
            taxa = 0.05;
        }
        return preco * Math.pow(taxa, ano);

    }


    @Override
    public String toString() {
        return "Carro{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", dataAquisicao=" + dataAquisicao +
                '}';
    }
}
