package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifpe.clinica.model.ItemReceituario;
import br.edu.ifpe.clinica.model.Receituario;
import br.edu.ifpe.clinica.service.ItemReceituarioService;
import br.edu.ifpe.clinica.service.MedicamentoService;
import br.edu.ifpe.clinica.service.ReceituarioService;

@Controller
@RequestMapping("/itens-receituario")
public class ItemReceituarioController {

    private final ItemReceituarioService itemService;
    private final ReceituarioService receituarioService;
    private final MedicamentoService medicamentoService;

    public ItemReceituarioController(ItemReceituarioService itemService,
                                     ReceituarioService receituarioService,
                                     MedicamentoService medicamentoService) {

        this.itemService = itemService;
        this.receituarioService = receituarioService;
        this.medicamentoService = medicamentoService;
    }


    @GetMapping("/novo/{codigoReceituario}")
    public String novo(@PathVariable Integer codigoReceituario,
                       Model model) {

        Receituario receituario =
                receituarioService.buscarPorCodigo(codigoReceituario);

        if (receituario == null) {
            return "redirect:/medicos/home";
        }

        ItemReceituario itemReceituario = new ItemReceituario();

        itemReceituario.setReceituario(receituario);

        model.addAttribute(
                "itemReceituario",
                itemReceituario
        );

        model.addAttribute(
                "receituario",
                receituario
        );

        model.addAttribute(
                "medicamentos",
                medicamentoService.listarTodos()
        );

        return "itemReceituario/formulario";
    }
    

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute ItemReceituario itemReceituario) {

        itemService.salvar(itemReceituario);

        return "redirect:/receituarios/"
                + itemReceituario.getReceituario().getCodigo();
    }

}