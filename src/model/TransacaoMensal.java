package model;

public class TransacaoMensal extends Transacao {
	
	//Atributo para o dia da transação mensal
	private int diaVencimento;
	
	public TransacaoMensal(String descricaoMensal, double valorMensal, TipoTransacao tipoMensal, int diaVencimento) {
		super(descricaoMensal, valorMensal, tipoMensal); //Chama o consturutor da classe mãe
		this.diaVencimento = diaVencimento;
	}

	//Getters e Setters
	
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
