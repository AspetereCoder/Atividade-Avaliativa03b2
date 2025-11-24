package main;

import java.util.Scanner;

import views.Interfaces;

public class Main {
	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		var appRodando = true;
		
		while (appRodando) {
			Interfaces.exibirMenuInicial();
			
			int acaoUsuario = scanner.nextInt();
			
			switch (acaoUsuario) {
			case 1:
				Interfaces.exibirMenuFuncionarios(scanner);
				break;
			case 2:
				Interfaces.exibirMenuConstrucoes(scanner);
				break;
			case 3:
				appRodando = false;
				break;
			default:
				System.out.println("Erro: ação inválida.");
				break;
			}
		}
		scanner.close();
	}
}
