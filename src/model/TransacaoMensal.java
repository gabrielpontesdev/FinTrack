package model;

public class TransacaoMensal extends Transacao {
	
	// Atributo para o dia da transação mensal
	private int diaVencimento;
	
	public TransacaoMensal(String descricaoMensal, double valorMensal, TipoTransacao tipoMensal, int diaVencimento) {
		super(descricaoMensal, valorMensal, tipoMensal); // Repassa os parâmetros para o construtor da classe mãe (Transacao)
		this.diaVencimento = diaVencimento;
	}

	//Getter e Setter
	
	public int getDiaVencimento() {
		return diaVencimento;
	}

	public void setDiaVencimento(int diaVencimento) {
		this.diaVencimento = diaVencimento;
	}

	@Override
	public String toString() {
		 return super.toString() + " | Vencimento: dia " + diaVencimento;
	}
}
