package br.com.ansetl.model;

public class Operadora {
    private String cnpj;
    private String registroANS;
    private String modalidade;
    private String uf;

    public Operadora(String cnpj, String registroANS, String modalidade, String uf) {
        this.cnpj = cnpj;
        this.registroANS = registroANS;
        this.modalidade = modalidade;
        this.uf = uf;
    }

    public String getCnpj() {
        return cnpj;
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
}
