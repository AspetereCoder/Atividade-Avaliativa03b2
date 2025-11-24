package controllers;

import java.util.ArrayList;

import models.Funcionario;
import services.FuncionariosService;

public class FuncionariosController {
	private static FuncionariosService funcService = new FuncionariosService();
	
	public static boolean cadastrarFuncionario(String nome, String cpf, String cargo, float salario) {
		var novoFuncionario = new Funcionario(nome, cpf, cargo, salario);

		if (cpf.length() > 11) {
			System.out.println("Erro: cpf deve conter 11 caracteres.");
			return false;
		}
		
		return funcService.cadastrarFuncionario(novoFuncionario);
	}
	
	public static boolean removerFuncionario(int id) {
		var funcionario = funcService.pegarFuncionarioPorId(id);
		
		// erro: não encontrou o funcionário
		if (funcionario == null) {
			System.out.println("Erro: funcionário não encontrado.");
			return false;
		}
		
		return funcService.removerFuncionario(funcionario);
	}
	
	public static boolean atualizarFuncionario(int id, String nome, String cargo, float salário) {
		var funcionario = funcService.pegarFuncionarioPorId(id);
		
		// erro: não encontrou o funcionário
		if (funcionario == null) {
			System.out.println("Erro: funcionário não encontrado");
			return false;
		}
		
		funcionario.setNome(nome);
		funcionario.setCargo(cargo);
		funcionario.setSalario(salário);
		
		return funcService.atualizarFuncionario(id, funcionario);
	}
	
	public static ArrayList<Funcionario> pegarFuncionarios() {
		return funcService.pegarFuncionarios();
	}
}	
