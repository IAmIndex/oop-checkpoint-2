package model.checkpoint02_oop;

public class Pacote {	
	private String codigo;
	private double pesoKg;
	private Status status;
	
	private static int contador = 0;
	public static enum Status {
		PENDENTE("Pendente"),
		EN_ROUTE("Em rota"),
		ENTREGUE("Entregue");
		
		private String descricao;
		
		private Status(String descricao) {
			this.descricao = descricao;
		}
		
		public String toString() {
			return descricao;
		}
	};
	
	public Pacote(double pesoKg) {
		this.codigo = "BR" + contador++;
		this.setPeso(pesoKg);
		this.status = Pacote.Status.PENDENTE;
	}
	
	public void setStatus(Status status) {
		// Aqui entraria lógica para validar quem está fazendo a alteração, mas decidi não implementar para manter a simplicidade
		this.status = status;
	}
	
	public void setPeso(double pesoKg) {
		if (pesoKg <= 0) {
			System.out.println("Peso inválido!");
			return;
		}
		
		this.pesoKg = pesoKg;
	}
	
	public String getCodigo() {
		return this.codigo;
	}
	
	public Status getStatus() {
		return this.status;
	}
	
	public double getPeso() {
		return this.pesoKg;
	}
}
