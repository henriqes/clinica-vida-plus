package br.edu.ifpe.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.Medicamento;
import br.edu.ifpe.clinica.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

    private final MedicamentoRepository repository;

    public MedicamentoService(MedicamentoRepository repository) {
        this.repository = repository;
    }


    public List<Medicamento> listarTodos() {
        return repository.listarTodos();
    }


    public Medicamento buscarPorCodigo(Integer codigo) {
        return repository.buscarPorCodigo(codigo);
    }


    public void salvar(Medicamento medicamento) {
        repository.salvar(medicamento);
    }


    public void atualizar(Medicamento medicamento) {
        repository.atualizar(medicamento);
    }


    public void excluir(Integer codigo) {
        repository.excluir(codigo);
    }

}