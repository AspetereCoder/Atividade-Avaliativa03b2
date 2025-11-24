package views;

import java.util.Scanner;

import controllers.FuncionariosController;
import models.Funcionario;
import services.FuncionariosService;

public class FuncionariosView {

	private static FuncionariosController funcController;
	private static Scanner scanner = new Scanner(System.in);

	public static void cadastrarFuncionario() {
		System.out.println("------------------------");
		System.out.print("Nome: ");
		var nome = scanner.nextLine();

		System.out.print("CPF (sem pontuação): ");
		var cpf = scanner.nextLine();

		System.out.print("Cargo: ");
		var cargo = scanner.nextLine();

		System.out.print("Salário: R$");
		var salario = scanner.nextFloat();
		scanner.nextLine();

		funcController.cadastrarFuncionario(nome, cpf, cargo, salario);
		System.out.println("------------------------");
	}

	public static void removerFuncionario() {
		System.out.println("------------------------");
		System.out.print("Id: ");
		var idFuncionario = scanner.nextInt();
		scanner.nextLine();

		funcController.removerFuncionario(idFuncionario);
		System.out.println("------------------------");
	}

	public static void editarFuncionario() {
		System.out.println("------------------------");
		System.out.print("Id: ");
		var idFuncionario = scanner.nextInt();
		scanner.nextLine();

		System.out.print("Novo nome: ");
		var novoNome = scanner.nextLine();

		System.out.print("Novo cargo: ");
		var novoCargo = scanner.nextLine();

		System.out.print("Novo salário: ");
		var novoSalario = scanner.nextFloat();

		funcController.atualizarFuncionario(idFuncionario, novoNome, novoCargo, novoSalario);
		System.out.println("------------------------");
	}

	protected static void listarFuncionarios() {
		System.out.println("-------------------------");
		int contadorId = 0;
		for (var funcionario : funcController.pegarFuncionarios()) {
			System.out.printf(
					"ID: %d - %s - CPF: %s - Cargo: %s - Salário: R$%.2f\n",
					contadorId,
					funcionario.getNome(),
					funcionario.getCpf(),
					funcionario.getCargo(),
					funcionario.getSalario()
			);
			contadorId++;
		}
		System.out.println("------------------------------");
	}
}
