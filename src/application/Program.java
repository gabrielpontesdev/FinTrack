package application;

import java.util.Locale;
import java.util.Scanner;

import controller.FinTracker;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		FinTracker fintracker = new FinTracker();
		
		System.out.println("===== FINTRACK - SEU CONTROLE FINANCEIRO =====");
		
		int opcao = 0;
		
		// LOOP do Programa
		
		do {
			System.out.println("1. Adiconar nova transação");
			System.out.println("2. Listar transações");
			System.out.println("3. Mostrar saldo atual");
			System.out.println("4. Remover transação");
			System.out.println("5. Sair");
			
			opcao = sc.nextInt();
			
			System.out.println();
			
			switch(opcao) {
				case 1:
					
				break;
				
				case 2:
					
					break;
					
				case 3:
					
					break;
					
				case 4:
					
					break;
					
				case 5:
					System.out.println("Saindo do sistema...");
					break;
					
				default:
					System.out.println("Opção inválida!");
					System.out.println();
			}
		
		} while (opcao != 5);
		
		
		
		
		
		
		
		
		sc.close();
	}

}
