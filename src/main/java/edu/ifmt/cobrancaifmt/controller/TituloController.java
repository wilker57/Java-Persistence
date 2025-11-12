
package edu.ifmt.cobrancaifmt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import edu.ifmt.cobrancaifmt.model.Titulo;
import edu.ifmt.cobrancaifmt.repository.Titulos;

@Controller
public class TituloController {
		
    private final Titulos repo;

    public TituloController(Titulos repo) {
        this.repo = repo;
    }

    @GetMapping("/titulos/novo")
    public String novo(Model model) {
        model.addAttribute("titulo", new Titulo());
        return "CadastroTitulo";
    }

    @PostMapping("/titulos")
    public String salvar(Titulo titulo) {
        repo.save(titulo);
        return "redirect:/titulos/novo";
    }

    @GetMapping("/titulos")
    public String listar(Model model) {
        model.addAttribute("titulos", repo.findAll());
        return "ListaTitulos";
    }
}
