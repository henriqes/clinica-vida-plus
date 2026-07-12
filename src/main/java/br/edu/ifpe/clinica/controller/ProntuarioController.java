package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifpe.clinica.model.Consulta;
import br.edu.ifpe.clinica.model.Prontuario;
import br.edu.ifpe.clinica.service.ConsultaService;
import br.edu.ifpe.clinica.service.ProntuarioService;

@Controller
@RequestMapping("/prontuarios")
public class ProntuarioController {


    private final ProntuarioService prontuarioService;
    private final ConsultaService consultaService;


    public ProntuarioController(ProntuarioService prontuarioService,
                                ConsultaService consultaService) {

        this.prontuarioService = prontuarioService;
        this.consultaService = consultaService;

    }



    // Abrir formulário de cadastro
    @GetMapping("/novo/{idConsulta}")
    public String novo(@PathVariable Integer idConsulta,
                       Model model) {


        Consulta consulta = consultaService.buscarPorCodigo(idConsulta);


        Prontuario prontuario = new Prontuario();

        prontuario.setConsulta(consulta);


        model.addAttribute("prontuario", prontuario);

        model.addAttribute("consulta", consulta);


        return "prontuario/formulario";

    }


    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Prontuario prontuario) {


        prontuarioService.salvar(prontuario);


        return "redirect:/consultas/"
                + prontuario.getConsulta().getCodigo();

    }


}