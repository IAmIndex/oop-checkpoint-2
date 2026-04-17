package model.checkpoint02_oop;

public class Caminhao extends Veiculo {
	private int numEixos;
	
	public Caminhao(String placa, double capacidade, int numEixos) {
		super(placa, capacidade);
		
		this.setNumEixos(numEixos);
	}
	
	private void setNumEixos(int numEixos) {
		if (numEixos < 1) {
			System.out.println("Número de eixos inválido!");
			return;
		}
		
		this.numEixos = numEixos;
	}
	
	public int getNumEixos() {
		return this.numEixos;
	}
}
