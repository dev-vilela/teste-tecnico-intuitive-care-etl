package br.com.ansetl.model;

public class Despesa {

    private String cnpj;
    private String razaoSocial;
    private String trimestre;
    private String ano;
    private double valor;

    private String registroANS;
    private String modalidade;
    private String uf;

    public Despesa(String cnpj, String razaoSocial,
                   String trimestre, String ano, double valor) {

        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
        this.trimestre = trimestre;
        this.ano = ano;
        this.valor = valor;
    }

    // ================= GETTERS =================

    public String getCnpj() {
        return cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getTrimestre() {
        return trimestre;
    }

    public String getAno() {
        return ano;
    }

    public double getValor() {
        return valor;
    }

    public String getRegistroANS() {
        return registroANS;
    }

    public String getModalidade() {
        return modalidade;
    }

    public String getUf() {
        return uf;
    }

    // ================= SETTERS =================

    public void setRegistroANS(String registroANS) {
        this.registroANS = registroANS;
    }

    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    // ================= CSV =================

    public String toCsv() {

        return cnpj + "," +
                razaoSocial + "," +
                trimestre + "," +
                ano + "," +
                valor;
    }
}
