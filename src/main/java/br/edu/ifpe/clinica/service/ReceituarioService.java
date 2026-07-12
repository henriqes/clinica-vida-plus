package br.edu.ifpe.clinica.service;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.Receituario;
import br.edu.ifpe.clinica.repository.ReceituarioRepository;

@Service
public class ReceituarioService {

    private final ReceituarioRepository repository;

    public ReceituarioService(ReceituarioRepository repository) {
        this.repository = repository;
    }


    public void salvar(Receituario receituario) {

        repository.salvar(receituario);

    }

    
    public Receituario buscarPorProntuario(Integer codigoProntuario) {

        return repository.buscarPorProntuario(codigoProntuario);

    }
    
    public Receituario buscarPorCodigo(Integer codigo) {
        return repository.buscarPorCodigo(codigo);
    }

}