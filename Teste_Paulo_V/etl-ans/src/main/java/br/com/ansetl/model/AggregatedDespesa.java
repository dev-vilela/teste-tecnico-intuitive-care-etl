package br.com.ansetl.model;

public class AggregatedDespesa {
    private String razao;
    private String uf;
    private double total;
    private double media;
    private double desvio;

    public AggregatedDespesa(String razao, String uf,
                             double total, double media, double desvio) {
        this.razao = razao;
        this.uf = uf;
        this.total = total;
        this.media = media;
        this.desvio = desvio;
    }

    public double getTotal() {
        return total;
    }

    public String toCsv() {
        return razao + "," + uf + "," +
                total + "," + media + "," + desvio;
    }
}
