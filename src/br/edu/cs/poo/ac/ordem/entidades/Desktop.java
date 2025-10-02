package br.edu.cs.poo.ac.ordem.entidades;

public class Desktop extends Equipamento{
	private boolean ehServidor;
	
	public Desktop(String descricao, boolean ehNovo, double valorEstimado, boolean ehServidor) {
		super(descricao, ehNovo, valorEstimado);
		this.ehServidor = ehServidor;
	}
	
	public String getIdTipo() {
		return "DE";
	}
	
	public boolean getEhServidor() {
		return ehServidor;
	}
	
	public void setEhServidor(boolean ehServidor) {
		this.ehServidor = ehServidor;
	}
}
