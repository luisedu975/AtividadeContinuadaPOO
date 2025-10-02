package br.edu.cs.poo.ac.ordem.entidades;

public class Equipamento{
	private String descricao;
	private boolean ehNovo;
	private double valorEstimado;
	
	public Equipamento(String descricao, boolean ehNovo, double valorEstimado) {
		this.descricao = descricao;
		this.ehNovo = ehNovo;
		this.valorEstimado = valorEstimado;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	public boolean getEhNovo() {
		return ehNovo;
	}
	
	public void setEhNovo(boolean ehNovo) {
		this.ehNovo = ehNovo;
	}
	
	public double getValorEstimado() {
		return valorEstimado;
	}
	
	public void setValorEstimado(double valorEstimado) {
		this.valorEstimado = valorEstimado;
	}
}
