package controller;

import java.util.ArrayList;
import model.TipoTransacao;
import model.Transacao;

public class FinTracker {

	private ArrayList<Transacao> transacoes;

	public FinTracker() {
		transacoes = new ArrayList<>();
	}

	public void adicionarTransacao(Transacao t) {
		transacoes.add(t);
		System.out.println("Transação adicionada com sucesso!");
	}

	public void listarTransacoes() {
		if (transacoes.isEmpty()) {
			System.out.println("Nenhuma transação cadastrada.");
			System.out.println();
			return;
		}

		int contador = 1;
		for (Transacao t : transacoes) {
			System.out.println(contador + ". " + t);
			contador++;
			System.out.println();
		}

	}

	public void removerTransacao(int indice) {
		if (indice < 0 || indice >= transacoes.size()) {
			// Caso o indíce seja inválido, mostra erro e para
			System.out.println("Índice inválido!");
			return;
		}
		Transacao removida = transacoes.remove(indice);
		System.out.println("Transação removida: " + removida.getDescricao());

	}

	public double calcularSaldoTotal() {
		double saldo = 0.0;

		for (Transacao t : transacoes) {
			if (t.getTipo() == TipoTransacao.RECEITA) {
				// Soma RECEITA
				saldo += t.getValor();
			} else if (t.getTipo() == TipoTransacao.DESPESA) {
				saldo -= t.getValor(); // Subtrai DESPESA
			}
		}
		return saldo;
	}
}
