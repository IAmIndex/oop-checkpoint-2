package model.checkpoint02_oop;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Veiculo {
	private String placa;
	private double capacidadeKg;
	
	public Veiculo(String placa, double capacidadeKg) {
		this.placa = placa;
		this.setCapacidadeKg(capacidadeKg);
	}
	
	public String getPlaca() {
		return this.placa;
	}
	
	public double getCapacidadeKg() {
		return this.capacidadeKg;
	}
	
	public void setPlaca(String placa) {
		placa = placa.trim();
		
		// Modelo ABC-1234 ou ABC0D12
		Pattern pattern = Pattern.compile("^(([A-Z]{3}-\\d{4})|([A-Z]{3}\\d[A-Z]\\d{2}))$");
		Matcher matcher = pattern.matcher(placa);
		
		if (!matcher.find()) {
			System.out.println("Placa inválida! Verifique-a novamente.");
			return;
		}
		
		this.placa = placa;
	}
	
	public void setCapacidadeKg(double capacidade) {
		if (capacidade <= 0) {
			System.out.println("Capacidade inválida!");
			return;
		}
		
		this.capacidadeKg = capacidade;
	}
}
