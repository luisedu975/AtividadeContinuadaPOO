package br.edu.cs.poo.ac.ordem.entidades;

import java.time.LocalDateTime;
import java.time.LocalDate;

import br.edu.cs.poo.ac.ordem.entidades.AtividadeContinuada.PrecoBase;

public class OrdemServico {
	private Cliente cliente;
	private PrecoBase precoBase;
	private Notebook notebook;
	private Desktop desktop;
	private LocalDateTime dataHoraAbertura;
	private int prazoEmDias;
	private double valor;
	
	public OrdemServico(Cliente cliente, PrecoBase precoBase, Notebook notebook, Desktop desktop,
						LocalDateTime dataHoraAbertura, int prazoEmDias, double valor) {
		this.cliente = cliente;
		this.precoBase = precoBase;
		this.notebook = notebook;
		this.desktop = desktop;
		this.dataHoraAbertura = dataHoraAbertura;
		this.prazoEmDias = prazoEmDias;
		this.valor = valor;
	}
	
	public LocalDate getDataEstimadaEntrega() {
		LocalDate dataEntrega;
		dataEntrega = dataHoraAbertura.toLocalDate().plusDays(prazoEmDias);
		return dataEntrega;
	}
	
    public String getNumero() {
        String tipoEquipamento = "";

        if (notebook != null) {
            tipoEquipamento = notebook.getIdTipo();
        } else if (desktop != null) {
            tipoEquipamento = desktop.getIdTipo();
        }

        int ano = dataHoraAbertura.getYear();
        int mes = dataHoraAbertura.getMonthValue();
        int dia = dataHoraAbertura.getDayOfMonth();
        int hora = dataHoraAbertura.getHour();
        int minuto = dataHoraAbertura.getMinute();

        String documento = cliente.getCpfCnpj();
        boolean isCnpj = documento != null && documento.length() == 14;

        String numero;
        if (isCnpj) {
            numero = tipoEquipamento 
                     + String.format("%04d%02d%02d%02d%02d", ano, mes, dia, hora, minuto)
                     + documento;
        } else {
            numero = String.format("%02d%04d%02d%02d%02d", mes, ano, dia, hora, minuto)
                     + "000" 
                     + documento;
        }
        return numero;
    }

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public PrecoBase getPrecoBase() {
		return precoBase;
	}

	public void setPrecoBase(PrecoBase precoBase) {
		this.precoBase = precoBase;
	}

	public Notebook getNotebook() {
		return notebook;
	}

	public void setNotebook(Notebook notebook) {
		this.notebook = notebook;
	}

	public Desktop getDesktop() {
		return desktop;
	}

	public void setDesktop(Desktop desktop) {
		this.desktop = desktop;
	}

	public LocalDateTime getDataHoraAbertura() {
		return dataHoraAbertura;
	}

	public void setDataHoraAbertura(LocalDateTime dataHoraAbertura) {
		this.dataHoraAbertura = dataHoraAbertura;
	}

	public int getPrazoEmDias() {
		return prazoEmDias;
	}

	public void setPrazoEmDias(int prazoEmDias) {
		this.prazoEmDias = prazoEmDias;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}
}
