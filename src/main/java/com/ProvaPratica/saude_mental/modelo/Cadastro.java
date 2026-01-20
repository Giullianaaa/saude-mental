package com.ProvaPratica.saude_mental.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Cadastro {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O nome deve ser informado!!")
	@Size(min = 2, message = "O nome deve ter no mínimo 2 caracteres")
	private String nome;
	
	@NotBlank(message = "O email deve ser informado!!")
	@Size(min = 2, message = "O email deve ter no mínimo 2 caracteres")
	private String email;
	
	@NotBlank(message = "O numero deve ser informado!!")
	@Size(min = 10, message = "O numero deve ter no minimo 10 caracteres")
	private String whatsapp;
	
	@NotBlank(message = "O campo mensagem deve ser preenchido")
	@Size(min = 2, message = "A mensagem deve ter no mínimo 2 caracteres")
	private String mensagem;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getWhatsapp() {
		return whatsapp;
	}

	public void setWhatsapp(String whatsapp) {
		this.whatsapp = whatsapp;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}
	
	

}
