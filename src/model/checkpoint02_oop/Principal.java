package model.checkpoint02_oop;

public class Principal {

	public static void main(String[] args) {
		 Pacote pacote = new Pacote(5);
		 Caminhao caminhao = new Caminhao("ABC1234", 1500, 4);
		 
		 Rota rota = new Rota(pacote, caminhao);
		 
		 System.out.println("Status atual do pacote: " + pacote.getStatus());
		 
		 rota.entregar();
		 
		 System.out.println("Status atual do pacote: " + pacote.getStatus());
	}

}
