package views;

import java.util.Scanner;

public class Interfaces {
	public static void exibirMenuInicial() {
		System.out.println("------------MENU------------");
		System.out.println("1 - Gerenciar funcionários");
		System.out.println("2 - Gerenciar construções");
		System.out.println("3 - Sair");
		System.out.print("Ação: ");
	}
	
	public static void exibirMenuFuncionarios(Scanner scanner) {
		var appRodando = true;
		while (appRodando) {
			System.out.println("----------FUNCIONÁRIOS----------");
			System.out.println("1 - Cadastrar Funcionário");
			System.out.println("2 - Listar funcionários");
			System.out.println("3 - Editar funcionário");
			System.out.println("4 - Remover funcionário");
			System.out.println("5 - Voltar");
			System.out.print("Ação: ");
			
			int acaoUsuario = scanner.nextInt();
			scanner.nextLine();
			
			switch (acaoUsuario) {
			case 1:
				FuncionariosView.cadastrarFuncionario();
				break;
			case 2:
				FuncionariosView.listarFuncionarios();
				break;
			case 3:
				FuncionariosView.editarFuncionario();
				break;
			case 4:
				FuncionariosView.removerFuncionario();
				break;
			case 5:
				appRodando = false;
				break;
			default:
				System.out.println("Erro: ação inválida");
				return;
			}
		}
	}
	
	public static void exibirMenuConstrucoes(Scanner scanner) {
		var appRodando = true;
		while (appRodando) {
			System.out.println("-----------CONSTRUÇÕES-----------");
			System.out.println("1 - Nova construção");
			System.out.println("2 - Listar construções");
			System.out.println("3 - Editar construção");
			System.out.println("4 - Remove construção");
			System.out.println("5 - Voltar");
			System.out.print("Ação: ");
			
			int acaoUsuario = scanner.nextInt();
			scanner.nextLine();
			
			switch (acaoUsuario) {
			case 1:
				ConstrucoesView.cadastrarConstrucao();
				break;
			case 2:
				ConstrucoesView.listarConstrucoes();
				break;
			case 3:
				ConstrucoesView.editarConstrucao();
			case 4:
				ConstrucoesView.removerConstrucao();
				break;
			case 5:
				appRodando = false;
				break;
			default:
				break;
			}
		}
	}
}
