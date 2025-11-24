package services;

import java.util.ArrayList;
import models.Construcao;

public class ConstrucoesService {
	private ArrayList<Construcao> dbConstrucoes = new ArrayList<Construcao>();
	
	public boolean cadastrarConstrucao(Construcao construcao) {
		return this.dbConstrucoes.add(construcao);
	}
	
	public ArrayList<Construcao> pegarConstrucoes() {
		return this.dbConstrucoes;
	}
	
	public Construcao pegarConstrucao(int id) {		
		return this.dbConstrucoes.get(id);
	}
	
	public boolean removerConstrucao(Construcao construcao) {
		return this.dbConstrucoes.remove(construcao);
	}
	
	public boolean atualizarConstrucao(int id, Construcao construcaoAtualizada) {
		this.dbConstrucoes.set(id, construcaoAtualizada);
		return true;
	}
}
