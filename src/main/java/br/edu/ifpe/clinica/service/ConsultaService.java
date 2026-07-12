package br.edu.ifpe.clinica.service;

import java.util.List;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import br.edu.ifpe.clinica.model.Consulta;
import br.edu.ifpe.clinica.repository.ConsultaRepository;

@Service
public class ConsultaService {

    private final ConsultaRepository repository;

    public ConsultaService(ConsultaRepository repository) {
        this.repository = repository;
    }

    public List<Consulta> listarTodos() {
        return repository.listarTodos();
    }

    public Consulta buscarPorCodigo(Integer codigo) {
        return repository.buscarPorCodigo(codigo);
    }

    public void salvar(Consulta consulta) {
        repository.salvar(consulta);
    }

    public void atualizar(Consulta consulta) {
        repository.atualizar(consulta);
    }

    public void excluir(Integer codigo) {
        repository.excluir(codigo);
    }
    
    public List<Consulta> listarRealizadasPorMedico(String crm) {
        return repository.listarRealizadasPorMedico(crm);
    }
    
    public List<Consulta> listarPendentesPorMedico(String crm) {
        return repository.listarPendentesPorMedico(crm);
    }
    
    public Consulta buscarPorId(Integer id) {
        return repository.buscarPorId(id);
    }
    
    public List<Consulta> listarRetornosPorMedico(String crm){

        return repository.listarRetornosPorMedico(crm);

    }
    
    public void salvarRetorno(Integer codigo,
            LocalDateTime dataHora) {

    	repository.salvarRetorno(codigo, dataHora);
    }
}