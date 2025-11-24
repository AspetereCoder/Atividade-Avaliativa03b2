package models;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Date;

public class Construcao {
	private String nome;
	private String endereco;
	private YearMonth dataInicio;
	private ArrayList<Funcionario> funcionariosAssociados;
	private float orcamento;
	private int quantidadeTrabalhadores;
	
	public Construcao(String nome, String endereco, YearMonth data) {
		this.setNome(nome);
		this.setEndereco(endereco);
		this.setData(data);
		this.setOrcamento(0);
		this.quantidadeTrabalhadores = 0;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNome(String novoNome) {
		if (novoNome.isBlank()) {
			System.out.println("Erro: nome inválido.");
			return;
		}
		
		this.nome = novoNome;
	}
	
	public String getEndereco() {
		return this.endereco;
	}
	
	public void setEndereco(String novoEndereco) {
		if (novoEndereco.isBlank()) {
			System.out.println("Erro: endereço inválido.");
			return;
		}
		
		this.endereco = novoEndereco;
	}
	
	public YearMonth getData() {
		return this.dataInicio;
	}
	
	public void setData(YearMonth novaData) {
		this.dataInicio = novaData;
	}
	
	public boolean atribuirFuncionario(Funcionario funcionario) {
		// validação: não permite repetir o funcionario
		if (funcionariosAssociados.contains(funcionario)) {
			System.out.println("Erro: funcionário já foi associado à obra.");
			return false;
		}
		
		this.quantidadeTrabalhadores++;
		return this.funcionariosAssociados.add(funcionario);
	}
	
	public ArrayList<Funcionario> pegarFuncionariosAssociados() {
		return this.funcionariosAssociados;
	}
	
	public float getOrcamento() {
		return this.orcamento;
	}
	
	public void setOrcamento(float valor) {
		if (valor < 0) {
			System.out.println("Erro: valor inválido.");
			return;
		}
		this.orcamento = valor;
	}
	
	public int getQuantidadeTrabalhadores() {
		return this.quantidadeTrabalhadores;
	}
}
