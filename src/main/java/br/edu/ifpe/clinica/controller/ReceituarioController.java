package br.edu.ifpe.clinica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifpe.clinica.model.Prontuario;
import br.edu.ifpe.clinica.model.Receituario;
import br.edu.ifpe.clinica.service.ItemReceituarioService;
import br.edu.ifpe.clinica.service.ProntuarioService;
import br.edu.ifpe.clinica.service.ReceituarioService;

@Controller
@RequestMapping("/receituarios")
public class ReceituarioController {

    private final ReceituarioService receituarioService;
    private final ProntuarioService prontuarioService;
    private final ItemReceituarioService itemReceituarioService;

    public ReceituarioController(
            ReceituarioService receituarioService,
            ProntuarioService prontuarioService,
            ItemReceituarioService itemReceituarioService) {

        this.receituarioService = receituarioService;
        this.prontuarioService = prontuarioService;
        this.itemReceituarioService = itemReceituarioService;
    }


    @GetMapping("/novo/{idProntuario}")
    public String novo(@PathVariable Integer idProntuario,
                       Model model) {

        Prontuario prontuario =
                prontuarioService.buscarPorCodigo(idProntuario);

        Receituario receituario = new Receituario();
        receituario.setProntuario(prontuario);

        model.addAttribute("receituario", receituario);
        model.addAttribute("prontuario", prontuario);

        return "receituario/formulario";
    }


    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Receituario receituario) {

        receituarioService.salvar(receituario);

        Prontuario prontuario =
                prontuarioService.buscarPorCodigo(
                        receituario.getProntuario().getCodigo());

        return "redirect:/consultas/" +
                prontuario.getConsulta().getCodigo();
    }

    @GetMapping("/{codigo}")
    public String detalhes(@PathVariable Integer codigo,
                           Model model) {

        Receituario receituario =
                receituarioService.buscarPorCodigo(codigo);

        model.addAttribute("receituario", receituario);

        model.addAttribute(
                "itens",
                itemReceituarioService.listarPorReceituario(codigo)
        );

        return "receituario/detalhe";
    }

}