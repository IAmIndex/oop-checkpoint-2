package model.checkpoint02_oop;

public class Moto extends Veiculo {
	private boolean temBau;
	
	public Moto(String placa, double capacidade, boolean temBau) {
		super(placa, capacidade);
		
		this.temBau = temBau;
	}
	
	public boolean getTemBau() {
		return this.temBau;
	}
}
