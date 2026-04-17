package model.checkpoint02_oop;

public class Rota {
	private Pacote pacote;
	private Veiculo veiculo;
	
	public Rota(Pacote pacote, Veiculo veiculo) {
		this.pacote = pacote;
		this.veiculo = veiculo;
		
		if (pacote.getPeso() > veiculo.getCapacidadeKg()) {
			System.out.println("Pacote muito pesado para este veículo! Utilize outro.");
		}
	}
	
	public void entregar() {
		if (this.pacote.getPeso() > this.veiculo.getCapacidadeKg()) {
			System.out.println("Pacote muito pesado para este veículo! Impossível levá-lo.");
			return;
		}
		
		System.out.println("Levando pacote " + pacote.getCodigo() + " no veiculo " + veiculo.getPlaca());
		pacote.setStatus(Pacote.Status.EN_ROUTE);
	}
	
	public Pacote getPacote() {
		return this.pacote;
	}
	
	public Veiculo getVeiculo() {
		return this.veiculo;
	}
}
