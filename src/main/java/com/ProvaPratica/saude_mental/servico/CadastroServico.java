package com.ProvaPratica.saude_mental.servico;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProvaPratica.saude_mental.excecao.CadastroNotFoundException;
import com.ProvaPratica.saude_mental.modelo.Cadastro;
import com.ProvaPratica.saude_mental.repotorio.CadastroRepositorio;



@Service 
public class CadastroServico {


	@Autowired
	private CadastroRepositorio cadastroRepositorio;
	
	public Cadastro criarCadastro(Cadastro cadastro) {
		return cadastroRepositorio.save(cadastro);
	}
	
	public List<Cadastro> buscarTodosCadastros(){
		return cadastroRepositorio.findAll();
	}
	
	public Cadastro buscarCadastroPorId(Long id)throws CadastroNotFoundException {
		Optional<Cadastro> opt = cadastroRepositorio.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		} else {
			throw new CadastroNotFoundException("Cadastro com id : " + id + " não existe");
		}		
	}
	
	public void apagarCadastro(Long id) throws CadastroNotFoundException {
		Cadastro cadastro = buscarCadastroPorId(id);
		cadastroRepositorio.delete(cadastro);
	}
}
