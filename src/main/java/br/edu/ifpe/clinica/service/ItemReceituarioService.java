package br.edu.ifpe.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.ItemReceituario;
import br.edu.ifpe.clinica.repository.ItemReceituarioRepository;

@Service
public class ItemReceituarioService {

    private final ItemReceituarioRepository repository;

    public ItemReceituarioService(ItemReceituarioRepository repository) {
        this.repository = repository;
    }


    public void salvar(ItemReceituario item) {

        repository.salvar(item);

    }


    public List<ItemReceituario> listarPorReceituario(Integer codigoReceituario) {

        return repository.listarPorReceituario(codigoReceituario);

    }

}