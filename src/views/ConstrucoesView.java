package views;

import java.util.Scanner;

import controllers.ConstrucoesController;

public class ConstrucoesView {
	private static Scanner scanner = new Scanner(System.in);
	
	public static void cadastrarConstrucao() {
		System.out.println("-------------------------");
		System.out.print("Nome: ");
		var nome = scanner.nextLine();
		
		System.out.print("Endereço: ");
		var endereco = scanner.nextLine();
		
		System.out.print("Ano de inicio: ");
		var ano = scanner.nextInt();
		scanner.nextLine();
		
		System.out.println("Mes de inicio: ");
		var mes = scanner.nextInt();
		scanner.nextLine();
		
		System.out.println("Orçamento inicial: ");
		var orcamento = scanner.nextFloat();
		
		ConstrucoesController.cadastrarConstrucao(nome, endereco, ano, mes, orcamento);
		
		System.out.println("-------------------------");
	}
	
	public static void listarConstrucoes() {
		System.out.println("-------------------------");
		var listaDeConstrucoes = ConstrucoesController.pegarConstrucoes();
		
		// encerra a execução caso a lista esteja vazia
		if (listaDeConstrucoes == null) {
			return;
		}
		
		int contadorId = 0;
		for (var construcao : listaDeConstrucoes) {
			System.out.println("------------------------");
			System.out.printf("| ID: %d\n", contadorId);
			System.out.printf("| Nome: %s\n", construcao.getNome());
			System.out.printf("| Endereço: %s\n", construcao.getEndereco());
			System.out.printf("| Orçamento: %.2f\n", construcao.getOrcamento());
			System.out.printf("| N° trabalhadores: %d\n", construcao.getQuantidadeTrabalhadores());
			System.out.println("------------------------");
		}
		System.out.println("-------------------------");
	}
	
	public static void editarConstrucao() {
		System.out.println("-------------------------");
		
		System.out.print("ID: ");
		var id = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Novo nome: ");
		var nome = scanner.nextLine();
		
		System.out.print("Novo endereço: ");
		var novoEndereco = scanner.nextLine();
		
		System.out.print("Novo orçamento: ");
		var novoOrcamento = scanner.nextFloat();
		
		System.out.println("Novo ano: ");
		var novoAno = scanner.nextInt();
		scanner.nextLine();
		
		System.out.println("Novo mês: ");
		var novoMes = scanner.nextInt();
		scanner.nextLine();
		
		ConstrucoesController.editarConstrucao(id, nome, novoEndereco, novoAno, novoMes, novoOrcamento);
		
		System.out.println("-------------------------");
	}
	
	public static void removerConstrucao() {
		System.out.println("-------------------------");
		
		System.out.print("ID: ");
		var id = scanner.nextInt();
		
		ConstrucoesController.removerConstrucao(id);
		System.out.println("-------------------------");
	}
}
