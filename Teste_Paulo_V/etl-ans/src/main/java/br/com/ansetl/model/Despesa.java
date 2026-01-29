package br.com.ansetl.model;

public class Despesa {

    private String cnpj;
    private String razaoSocial;
    private String trimestre;
    private String ano;
    private double valor;

    public Despesa(String cnpj, String razaoSocial,
                   String trimestre, String ano, double valor) {

        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
        this.trimestre = trimestre;
        this.ano = ano;
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public String toCsv() {

        return cnpj + "," +
                razaoSocial + "," +
                trimestre + "," +
                ano + "," +
                valor;
    }
}
