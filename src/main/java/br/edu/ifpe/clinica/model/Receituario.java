package br.edu.ifpe.clinica.model;

public class Receituario {

    private Integer codigo;
    private String observacao;
    private Prontuario prontuario;

    public Receituario() {
    }

    public Receituario(Integer codigo, String observacao, Prontuario prontuario) {
        this.codigo = codigo;
        this.observacao = observacao;
        this.prontuario = prontuario;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Prontuario getProntuario() {
        return prontuario;
    }

    public void setProntuario(Prontuario prontuario) {
        this.prontuario = prontuario;
    }

    @Override
    public String toString() {
        return "Receituario{" +
                "codigo=" + codigo +
                ", observacao='" + observacao + '\'' +
                ", prontuario=" + prontuario +
                '}';
    }
}