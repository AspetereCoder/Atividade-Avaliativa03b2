package controllers;

import java.time.YearMonth;
import java.util.ArrayList;

import models.Construcao;
import services.ConstrucoesService;

public class ConstrucoesController {
	private static ConstrucoesService construcoesService = new ConstrucoesService();

	public static boolean cadastrarConstrucao(String nome, String endereco, int ano, int mes, float orcamento) {
		var data = YearMonth.of(ano, mes);
		var novaConstrucao = new Construcao(nome, endereco, data);
		novaConstrucao.setOrcamento(orcamento);

		return construcoesService.cadastrarConstrucao(novaConstrucao);
	}

	public static ArrayList<Construcao> pegarConstrucoes() {
		var listaDeConstrucoes = construcoesService.pegarConstrucoes();

		// checa se existe alguma construção cadastrada
		if (listaDeConstrucoes.size() == 0) {
			System.out.println("Erro: nenhuma construção cadastrada.");
			return null;
		}

		return construcoesService.pegarConstrucoes();
	}

	public static boolean removerConstrucao(int id) {
		var construcao = construcoesService.pegarConstrucao(id);

		if (construcao == null) {
			System.out.println("Erro: construção não encontrada.");
			return false;
		}

		return construcoesService.removerConstrucao(construcao);
	}

	public static boolean editarConstrucao(int id, String novoNome, String novoEndereco, int ano, int mes,
			float novoOrcamento) {
		if (id < 0 || id > construcoesService.pegarConstrucoes().size()) {
			System.out.println("Erro: id inválido.");
			return false;
		} else if (ano <= 0 || mes <= 0 || mes > 12) {
			System.out.println("Erro: ano ou mês invalido.");
			return false;
		}
		
		var construcao = construcoesService.pegarConstrucao(id);

		if (construcao == null) {
			System.out.println("Erro: construção não encontrada.");
			return false;
		}

		YearMonth novaData = YearMonth.of(ano, mes);

		construcao.setNome(novoNome);
		construcao.setEndereco(novoEndereco);
		construcao.setData(novaData);
		construcao.setOrcamento(novoOrcamento);
		
		return true;
	}
}
