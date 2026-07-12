package br.edu.ifpe.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.Paciente;
import br.edu.ifpe.clinica.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public List<Paciente> listarTodos() {
        return repository.listarTodos();
    }

    public Paciente buscarPorCpf(String cpf) {
        return repository.buscarPorCpf(cpf);
    }

    public void salvar(Paciente paciente) {
        repository.salvar(paciente);
    }

    public void atualizar(Paciente paciente) {
        repository.atualizar(paciente);
    }

    public void excluir(String cpf) {
        repository.excluir(cpf);
    }


}