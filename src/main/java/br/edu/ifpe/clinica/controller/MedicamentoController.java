package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifpe.clinica.model.Medicamento;
import br.edu.ifpe.clinica.service.MedicamentoService;

@Controller
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }


    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "medicamentos",
                medicamentoService.listarTodos()
        );

        return "medicamento/lista";
    }


    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute(
                "medicamento",
                new Medicamento()
        );

        return "medicamento/formulario";
    }


    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medicamento medicamento,
                         RedirectAttributes redirectAttributes) {

        medicamentoService.salvar(medicamento);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Medicamento cadastrado com sucesso!"
        );

        return "redirect:/medicamentos";
    }


    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable Integer codigo,
                         Model model) {

        model.addAttribute(
                "medicamento",
                medicamentoService.buscarPorCodigo(codigo)
        );

        return "medicamento/formulario";
    }


    @PostMapping("/atualizar")
    public String atualizar(@ModelAttribute Medicamento medicamento,
                            RedirectAttributes redirectAttributes) {

        medicamentoService.atualizar(medicamento);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Medicamento atualizado com sucesso!"
        );

        return "redirect:/medicamentos";
    }

    // =====================================================
    // EXCLUIR
    // =====================================================

    @GetMapping("/excluir/{codigo}")
    public String excluir(@PathVariable Integer codigo,
                          RedirectAttributes redirectAttributes) {

        try {

            medicamentoService.excluir(codigo);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Medicamento removido com sucesso!"
            );

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    "Não foi possível remover o medicamento."
            );

        }

        return "redirect:/medicamentos";
    }

}