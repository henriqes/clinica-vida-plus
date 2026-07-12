package br.edu.ifpe.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.Medico;
import br.edu.ifpe.clinica.repository.MedicoRepository;

@Service
public class MedicoService {

    private final MedicoRepository repository;

    public MedicoService(MedicoRepository repository) {
        this.repository = repository;
    }

    public List<Medico> listarTodos() {
        return repository.listarTodos();
    }

    public Medico buscarPorCrm(String crm) {
        return repository.buscarPorCrm(crm);
    }

    public void salvar(Medico medico) {
        repository.salvar(medico);
    }

    public void atualizar(Medico medico) {
        repository.atualizar(medico);
    }

    public void excluir(String crm) {
        repository.excluir(crm);
    }

}