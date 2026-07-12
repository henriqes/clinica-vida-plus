package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifpe.clinica.model.Paciente;
import br.edu.ifpe.clinica.service.PacienteService;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("pacientes", service.listarTodos());

        return "paciente/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("paciente", new Paciente());

        return "paciente/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Paciente paciente,
                         RedirectAttributes redirectAttributes) {

        service.salvar(paciente);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Paciente cadastrado com sucesso.");

        return "redirect:/pacientes";
    }

    @GetMapping("/editar/{cpf}")
    public String editar(@PathVariable String cpf, Model model) {

        model.addAttribute("paciente", service.buscarPorCpf(cpf));

        return "paciente/formulario";
    }

    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Paciente paciente,
                            RedirectAttributes redirectAttributes) {

        service.atualizar(paciente);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Paciente atualizado com sucesso.");

        return "redirect:/pacientes";
    }

    @GetMapping("/excluir/{cpf}")
    public String excluir(@PathVariable String cpf,
                          RedirectAttributes redirectAttributes) {

        service.excluir(cpf);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Paciente removido com sucesso.");

        return "redirect:/pacientes";
    }

}