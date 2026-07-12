package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifpe.clinica.model.Consulta;
import br.edu.ifpe.clinica.model.Prontuario;
import br.edu.ifpe.clinica.model.Receituario;
import br.edu.ifpe.clinica.service.ConsultaService;
import br.edu.ifpe.clinica.service.MedicoService;
import br.edu.ifpe.clinica.service.PacienteService;
import br.edu.ifpe.clinica.service.ProntuarioService;
import br.edu.ifpe.clinica.service.ReceituarioService;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;
    private final MedicoService medicoService;
    private final PacienteService pacienteService;
    private final ProntuarioService prontuarioService;
    private final ReceituarioService receituarioService;

    public ConsultaController(ConsultaService consultaService,
                              MedicoService medicoService,
                              PacienteService pacienteService,
                              ProntuarioService prontuarioService,
                              ReceituarioService receituarioService) {

        this.consultaService = consultaService;
        this.medicoService = medicoService;
        this.pacienteService = pacienteService;
        this.prontuarioService = prontuarioService;
        this.receituarioService = receituarioService;
    }


    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "consultas",
                consultaService.listarTodos()
        );

        return "consulta/lista";
    }


    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute(
                "consulta",
                new Consulta()
        );

        model.addAttribute(
                "medicos",
                medicoService.listarTodos()
        );

        model.addAttribute(
                "pacientes",
                pacienteService.listarTodos()
        );

        return "consulta/formulario";
    }



    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Consulta consulta,
                         RedirectAttributes redirectAttributes) {

        consultaService.salvar(consulta);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Consulta cadastrada com sucesso!"
        );

        return "redirect:/consultas";
    }


    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable Integer codigo,
                         Model model) {

        model.addAttribute(
                "consulta",
                consultaService.buscarPorCodigo(codigo)
        );

        model.addAttribute(
                "medicos",
                medicoService.listarTodos()
        );

        model.addAttribute(
                "pacientes",
                pacienteService.listarTodos()
        );

        return "consulta/formulario";
    }


    // =====================================================
    // ATUALIZAR
    // =====================================================

    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Consulta consulta,
                            RedirectAttributes redirectAttributes) {

        consultaService.atualizar(consulta);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Consulta atualizada com sucesso!"
        );

        return "redirect:/consultas";
    }


    @GetMapping("/excluir/{codigo}")
    public String excluir(@PathVariable Integer codigo,
                          RedirectAttributes redirectAttributes){

        try{

            consultaService.excluir(codigo);

            redirectAttributes.addFlashAttribute(
                "sucesso",
                "Consulta removida com sucesso!"
            );

        }catch(Exception e){

            redirectAttributes.addFlashAttribute(
                "erro",
                "Não é possível excluir esta consulta porque ela possui prontuário."
            );

        }

        return "redirect:/consultas";
    }


    @GetMapping("/{id}")
    public String detalhes(@PathVariable Integer id,
                           Model model) {

        Consulta consulta = consultaService.buscarPorId(id);

        Prontuario prontuario =
                prontuarioService.buscarPorConsulta(id);

        Receituario receituario = null;

        if (prontuario != null) {
            receituario =
                    receituarioService.buscarPorProntuario(
                            prontuario.getCodigo()
                    );
        }

        model.addAttribute("consulta", consulta);
        model.addAttribute("prontuario", prontuario);
        model.addAttribute("receituario", receituario);

        return "consulta/detalhe";
    }
    
    
    @GetMapping("/retorno/{codigo}")
    public String retorno(@PathVariable Integer codigo,
                          Model model){

        Consulta consulta =
                consultaService.buscarPorCodigo(codigo);

        model.addAttribute("consulta", consulta);

        return "consulta/retorno";
    }
    
    @PostMapping("/retorno/salvar")
    public String salvarRetorno(@RequestParam Integer codigo,
                                @RequestParam
                                @org.springframework.format.annotation.DateTimeFormat(
                                        pattern = "yyyy-MM-dd'T'HH:mm")
                                java.time.LocalDateTime dataHora){

        consultaService.salvarRetorno(codigo, dataHora);

        return "redirect:/consultas/" + codigo;
    }
    

}