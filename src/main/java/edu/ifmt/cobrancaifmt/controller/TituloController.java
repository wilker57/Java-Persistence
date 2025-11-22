package edu.ifmt.cobrancaifmt.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.ui.Model;
import edu.ifmt.cobrancaifmt.model.Titulo;
import edu.ifmt.cobrancaifmt.repository.Titulos;

@Controller
@RequestMapping("/titulos") 
public class TituloController {
		
    private final Titulos repo;

    public TituloController(Titulos repo) {
        this.repo = repo;
    }

    
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("titulo", new Titulo());
        return "CadastroTitulo"; 
    }

    
    @PostMapping
    public ModelAndView salvar(Titulo titulo) {
        
        repo.save(titulo);  

        ModelAndView mv = new ModelAndView("CadastroTitulo");
        mv.addObject("mensagem", "Foi salvo com sucesso!");
        mv.addObject("titulo", new Titulo()); 

        return mv;
    }

    
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("titulos", repo.findAll());
        return "ListaTitulos";
    }
}
