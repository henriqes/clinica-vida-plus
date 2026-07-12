package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifpe.clinica.model.Medico;
import br.edu.ifpe.clinica.service.MedicoService;
import br.edu.ifpe.clinica.service.ConsultaService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService service;
    private final ConsultaService consultaService;

    public MedicoController(MedicoService service,
                            ConsultaService consultaService) {
        this.service = service;
        this.consultaService = consultaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("medicos", service.listarTodos());
        return "medico/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("medico", new Medico());
        return "medico/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medico medico,
                         RedirectAttributes redirectAttributes) {

        service.salvar(medico);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Médico cadastrado com sucesso.");

        return "redirect:/medicos";
    }

    @GetMapping("/editar/{crm}")
    public String editar(@PathVariable String crm, Model model) {

        model.addAttribute("medico",
                service.buscarPorCrm(crm));

        return "medico/formulario";
    }

    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Medico medico,
                            RedirectAttributes redirectAttributes) {

        service.atualizar(medico);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Médico atualizado com sucesso.");

        return "redirect:/medicos";
    }

    @GetMapping("/excluir/{crm}")
    public String excluir(@PathVariable String crm,
                          RedirectAttributes redirectAttributes) {

        try {
            service.excluir(crm);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Médico removido com sucesso.");

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    "Não foi possível excluir o médico.");
        }

        return "redirect:/medicos";
    }

    // LOGIN
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login-medico")
    public String logar(@RequestParam String crm,
                        @RequestParam String senha,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {

        Medico medico = service.buscarPorCrm(crm);

        if (medico == null || !medico.getSenha().equals(senha)) {

            redirectAttributes.addFlashAttribute("erro", "CRM ou senha inválidos");
            return "redirect:/medicos/login";
        }

        session.setAttribute("medicoLogado", medico);

        return "redirect:/medicos/home";
    }

    @GetMapping("/home")
    public String homeMedico(HttpSession session, Model model) {

        Medico medico = (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/medicos/login";
        }

        model.addAttribute("consultas",
        		consultaService.listarPendentesPorMedico(medico.getCrm()));
        
        model.addAttribute(
        	    "retornos",
        	    consultaService.listarRetornosPorMedico(medico.getCrm())
        	);

        return "medico/home";
    }
    
    @GetMapping("/consultas-realizadas")
    public String consultasRealizadas(HttpSession session,
                                      Model model) {

        Medico medico =
                (Medico) session.getAttribute("medicoLogado");

        if (medico == null) {
            return "redirect:/medicos/login";
        }

        model.addAttribute(
                "consultas",
                consultaService.listarRealizadasPorMedico(
                        medico.getCrm()
                )
        );

        return "medico/consultas-realizadas";
    }
}