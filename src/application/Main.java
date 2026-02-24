package application;

import java.util.Locale;
import java.util.Scanner;

import controller.FinTracker;
import model.TipoTransacao;
import model.Transacao;
import model.TransacaoMensal;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		FinTracker fintracker = new FinTracker();

		System.out.println("===== FINTRACK - SEU CONTROLE FINANCEIRO =====");

		int opcao = 0;

		// LOOP do Programa com Do While

		do {
			System.out.println("1. Adiconar nova transação");
			System.out.println("2. Listar transações");
			System.out.println("3. Mostrar saldo atual");
			System.out.println("4. Remover transação");
			System.out.println("5. Adiconar nova transação mensal");
			System.out.println("6. Sair");

			opcao = sc.nextInt();
			sc.nextLine();
			System.out.println();

			switch (opcao) {
			case 1:
				System.out.print("Digite a descrição: ");
				String descricao = sc.nextLine();

				System.out.print("Digite o valor: ");
				double valor = sc.nextDouble();
				sc.nextLine(); // Limpeza de buffer

				System.out.println("Escolha o tipo: ");
				System.out.println("[1] Receita ");
				System.out.println("[2] Despesa ");

				System.out.print("Opção: ");
				int opcaoTipo = sc.nextInt();

				TipoTransacao tipo;

				if (opcaoTipo == 1) {
					tipo = TipoTransacao.RECEITA;
				} else if (opcaoTipo == 2) {
					tipo = TipoTransacao.DESPESA;
				} else {
					System.out.println("Opção inválida, tente novamente! ");
					break;
				}

				Transacao novaTransacao = new Transacao(descricao, valor, tipo);

				fintracker.adicionarTransacao(novaTransacao);

				System.out.println();

				break;

			case 2:
				fintracker.listarTransacoes(); // Chamando metódo para listar as transações

				break;

			case 3:
				double saldo = fintracker.calcularSaldoTotal();
				System.out.println("Saldo: " + saldo);

				break;

			case 4:
				fintracker.listarTransacoes();
				System.out.print("Digite o número da transação a remover: ");
				int numero = sc.nextInt();
				int indice = numero - 1; // Conversão da contagem do usuário (inicia em 1) para o índice do Java (inicia em 0)
				fintracker.removerTransacao(indice);
				System.out.println();

				break;

			case 5:
				System.out.print("Digite a descrição: ");
				String descricaoMensal = sc.nextLine();

				System.out.print("Digite o valor: ");
				double valorMensal = sc.nextDouble();
				sc.nextLine();

				System.out.print("Digite o dia do vencimento: ");
				int diaVencimento = sc.nextInt();

				System.out.println("Escolha o tipo: ");
				System.out.println("[1] Receita ");
				System.out.println("[2] Despesa ");

				System.out.print("Opção: ");
				int opcaoTipoMensal = sc.nextInt();
				sc.nextLine();

				TipoTransacao tipoMensal = null; // Valor inicial nulo antes da escolha do usuário

				if (opcaoTipoMensal == 1) {
					tipoMensal = TipoTransacao.RECEITA;
				} else if (opcaoTipoMensal == 2) {
					tipoMensal = TipoTransacao.DESPESA;
				} else {
					System.out.println("Opção inválida, tente novamente!");
					break;
				}

				TransacaoMensal novaTransacaoMensal = new TransacaoMensal(descricaoMensal, valorMensal, tipoMensal,
						diaVencimento);

				fintracker.adicionarTransacao(novaTransacaoMensal);

				System.out.println();

				break;

			case 6:
				System.out.println("Saindo do FINTRACK - SEU CONTROLE FINANCEIRO");
				break;

			default:
				System.out.println("Opção inválida! Tente as opções válidas");
				System.out.println();
			}

		} while (opcao != 6);

		sc.close();
	}

}
