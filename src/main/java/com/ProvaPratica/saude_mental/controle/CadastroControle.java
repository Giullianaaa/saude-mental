package com.ProvaPratica.saude_mental.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ProvaPratica.saude_mental.excecao.CadastroNotFoundException;
import com.ProvaPratica.saude_mental.modelo.Cadastro;
import com.ProvaPratica.saude_mental.servico.CadastroServico;

import jakarta.validation.Valid;


@Controller
public class CadastroControle {

	@Autowired
	private CadastroServico cadastroServico;
	
	
	
	@GetMapping("/")
	public String indexCadastro() {
		return "/index";
	}
	
	@GetMapping("/cadastro")
	public String novoCadastro(Model model) {
		Cadastro cadastro = new Cadastro();
		model.addAttribute("contato",cadastro);
		return "/cadastro";
	}
	
	@PostMapping("/contatos")
	public String gravarCadastro(@ModelAttribute("contato") @Valid Cadastro cadastro, BindingResult erros, RedirectAttributes attributes) {
		if(erros.hasErrors()) {
			return "/cadastro";
		}
		attributes.addFlashAttribute("mensagem", "Cadastrado com sucesso!");
		cadastroServico.criarCadastro(cadastro);
		return "redirect:/cadastro";
	}
	
	@GetMapping("/lista")
    public String listarCadastros(Model model) {	
		List<Cadastro> cadastro = cadastroServico.buscarTodosCadastros();
		model.addAttribute("listaCadastro",cadastro);
		return "/lista";
    }
	
	@GetMapping("/apagar/{id}")
    public String apagarCadastro(@PathVariable("id") long id, RedirectAttributes attributes) {	
		try {
			cadastroServico.apagarCadastro(id);
		} catch (CadastroNotFoundException e) {
			attributes.addFlashAttribute("mensagemErro", e.getMessage());
		}
        return "redirect:/";
    }
	
	
}
