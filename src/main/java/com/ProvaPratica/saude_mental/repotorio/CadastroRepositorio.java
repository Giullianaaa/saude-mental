package com.ProvaPratica.saude_mental.repotorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProvaPratica.saude_mental.modelo.Cadastro;

public interface CadastroRepositorio extends JpaRepository<Cadastro, Long> {
	

}
