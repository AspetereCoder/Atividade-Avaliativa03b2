package models;

import java.util.ArrayList;

public class Funcionario {
	private String nome;
	private String cpf;
	private String cargo;
	private float salario = 0;


	public Funcionario(String nome, String cpf, String cargo, float salario) {
		setNome(nome);
		setCpf(cpf);
		setCargo(cargo);
		setSalario(salario);
	}

	public String getNome() {
		return this.nome;
	}
	
	public void setNome(String novoNome)
	{
		if (novoNome.isBlank())
		{
			System.out.println("Erro: nome inválido.");
			return;
		}
		
		this.nome = novoNome;
	}

	public String getCpf() {
		return this.cpf;
	}
	
	public void setCpf(String novoCpf) {
		// validação: aceita apenas cpf com 11 digitos
		if (novoCpf.length() != 11) {
			System.out.println("Erro: cpf inválido.");
			return;
		}
		this.cpf = novoCpf;
	}

	public String getCargo() {
		return this.cargo;
	}
	
	public void setCargo(String novoCargo) {
		if (novoCargo.isBlank()) {
			System.out.println("Erro: cargo inválido.");
			return;
		}
		this.cargo = novoCargo;
	}

	public float getSalario() {
		return this.salario;
	}
	
	public void setSalario(float novoSalario) {
		// validação: não permite salário menor que o atual e nem negativo
		if (!(novoSalario > 0 && novoSalario > this.salario)) {
			System.out.println("Erro: salário inválido.");
			return;
		}
		this.salario = novoSalario;
	}
}
