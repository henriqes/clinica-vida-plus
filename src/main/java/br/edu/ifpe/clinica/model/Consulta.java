package br.edu.ifpe.clinica.model;

import java.time.LocalDateTime;

public class Consulta {

    private Integer codigo;

    private LocalDateTime dataHora;
    private LocalDateTime dataHoraVolta;
    private String observacao;

    // 🔥 chaves estrangeiras (isso evita dor de cabeça no JDBC)
    private String cpfPaciente;
    private String crmMedico;

    // (opcional para exibição na tela — NÃO usar no insert/update direto)
    private Paciente paciente;
    private Medico medico;

    public Consulta() {
    }

    public Consulta(Integer codigo,
                    LocalDateTime dataHora,
                    LocalDateTime dataHoraVolta,
                    String observacao,
                    String cpfPaciente,
                    String crmMedico) {

        this.codigo = codigo;
        this.dataHora = dataHora;
        this.dataHoraVolta = dataHoraVolta;
        this.observacao = observacao;
        this.cpfPaciente = cpfPaciente;
        this.crmMedico = crmMedico;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public LocalDateTime getDataHoraVolta() {
        return dataHoraVolta;
    }

    public void setDataHoraVolta(LocalDateTime dataHoraVolta) {
        this.dataHoraVolta = dataHoraVolta;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public void setCpfPaciente(String cpfPaciente) {
        this.cpfPaciente = cpfPaciente;
    }

    public String getCrmMedico() {
        return crmMedico;
    }

    public void setCrmMedico(String crmMedico) {
        this.crmMedico = crmMedico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "codigo=" + codigo +
                ", dataHora=" + dataHora +
                ", dataHoraVolta=" + dataHoraVolta +
                ", observacao='" + observacao + '\'' +
                ", cpfPaciente='" + cpfPaciente + '\'' +
                ", crmMedico='" + crmMedico + '\'' +
                '}';
    }
}