package services;

import models.Funcionario;
import java.util.ArrayList;

public class FuncionariosService {
	private ArrayList<Funcionario> dbFuncionarios = new ArrayList<Funcionario>();
	
	public boolean cadastrarFuncionario(Funcionario funcionario) {
		return this.dbFuncionarios.add(funcionario);
		
	}
	
	public ArrayList<Funcionario> pegarFuncionarios() {
		return this.dbFuncionarios;
	}
	
	public Funcionario pegarFuncionarioPorCpf(String cpf) {
		for (var func : this.dbFuncionarios) {
			if (func.getCpf().equals(cpf)) {
				return func;
			}
		}
		return null;
	}
	
	public Funcionario pegarFuncionarioPorId(int id) {
		// validação do id
		if (id < 0 || id >= dbFuncionarios.size()) {
			System.out.println("Erro: id inválido.");
			return null;
		}
		
		var func = this.dbFuncionarios.get(id);
		
		return func;
		
	}
	
	public boolean removerFuncionario(Funcionario funcionario) {
		return this.dbFuncionarios.remove(funcionario);
	}
	
	public boolean atualizarFuncionario(int id, Funcionario novoFuncionario) {
		this.dbFuncionarios.set(id, novoFuncionario);
		return true;
	}
}
