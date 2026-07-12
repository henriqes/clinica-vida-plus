package br.edu.ifpe.clinica.model;

public class ItemReceituario {

    private Integer codigo;
    private Receituario receituario;
    private Medicamento medicamento;
    private Integer dosagem;
    private Integer intervaloEntreDoses;
    private String observacao;

    public ItemReceituario() {
    }

    public ItemReceituario(Integer codigo, Receituario receituario, Medicamento medicamento,
                           Integer dosagem, Integer intervaloEntreDoses, String observacao) {
        this.codigo = codigo;
        this.receituario = receituario;
        this.medicamento = medicamento;
        this.dosagem = dosagem;
        this.intervaloEntreDoses = intervaloEntreDoses;
        this.observacao = observacao;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public Receituario getReceituario() {
        return receituario;
    }

    public void setReceituario(Receituario receituario) {
        this.receituario = receituario;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public Integer getDosagem() {
        return dosagem;
    }

    public void setDosagem(Integer dosagem) {
        this.dosagem = dosagem;
    }

    public Integer getIntervaloEntreDoses() {
        return intervaloEntreDoses;
    }

    public void setIntervaloEntreDoses(Integer intervaloEntreDoses) {
        this.intervaloEntreDoses = intervaloEntreDoses;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    @Override
    public String toString() {
        return "ItemReceituario{" +
                "codigo=" + codigo +
                ", receituario=" + receituario +
                ", medicamento=" + medicamento +
                ", dosagem=" + dosagem +
                ", intervaloEntreDoses=" + intervaloEntreDoses +
                ", observacao='" + observacao + '\'' +
                '}';
    }
}