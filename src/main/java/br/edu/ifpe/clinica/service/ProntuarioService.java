package br.edu.ifpe.clinica.service;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.Prontuario;
import br.edu.ifpe.clinica.repository.ProntuarioRepository;

@Service
public class ProntuarioService {

    private final ProntuarioRepository repository;

    public ProntuarioService(ProntuarioRepository repository) {
        this.repository = repository;
    }

    public void salvar(Prontuario prontuario) {
        repository.salvar(prontuario);
    }

    public Prontuario buscarPorConsulta(Integer codigoConsulta) {
        return repository.buscarPorConsulta(codigoConsulta);
    }

    public Prontuario buscarPorCodigo(Integer codigo) {
        return repository.buscarPorCodigo(codigo);
    }

}