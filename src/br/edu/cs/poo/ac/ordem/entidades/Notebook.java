package br.edu.cs.poo.ac.ordem.entidades;

public class Notebook extends Equipamento{
	private boolean carregaDadosSensiveis;
	
	public Notebook(String descricao, boolean ehNovo, double valorEstimado, boolean carregaDadosSensiveis) {
		super(descricao, ehNovo, valorEstimado);
		this.carregaDadosSensiveis = carregaDadosSensiveis;
	}
	
	public String getIdTipo() {
		return "NO";
	}
	
	public boolean getCarregaDadosSensiveis() {
		return carregaDadosSensiveis;
	}
	
	public void setCarregaDadosSensiveis(boolean carregaDadosSensiveis) {
		this.carregaDadosSensiveis = carregaDadosSensiveis;
	}
}
