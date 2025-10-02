package br.edu.cs.poo.ac.ordem.entidades;

public class AtividadeContinuada{
	
	public enum TipoOrdem{
		MANUTENCAO(1, "Manutenção"),
		CONFIGURACAO(2, "Configuração"),
		UPGRADE(3, "Upgrade");
		
		private int codigo;
		private String nome;
		
	    private TipoOrdem(int codigo, String nome) {
	        this.codigo = codigo;
	        this.nome = nome;
	    }
	    
	    public int getCodigo() {
	    	return codigo;
	    }
	    
	    public String getNome() {
	    	return nome;
	    }
	    
	    public static TipoOrdem getTipoOrdem(int codigo) {
	    	for (TipoOrdem tipo : TipoOrdem.values()) {
	            if (tipo.getCodigo() == codigo) {
	                return tipo;
	            }
	        }
	        return null;
	    }
	}
	
	public enum Dificuldade {
		NORMAL(1, "Normal"),
		DIFICIL(2, "Dificil");
		
		private int codigo;
		private String nome;
		
		private Dificuldade(int codigo, String nome) {
			this.codigo = codigo;
			this.nome = nome;
		}
		
		public int getCodigo() {
			return codigo;
		}
		
		public String getNome() {
			return nome;
		}
		
		public static Dificuldade getDificuldade(int codigo) {
			for(Dificuldade dificuldade: Dificuldade.values()) {
				if(dificuldade.getCodigo() == codigo) {
					return dificuldade;
				}
			}
			return null;
		}
	}
	
	public enum PrecoBase {
		MANUTENCAO_NORMAL(TipoOrdem.MANUTENCAO, Dificuldade.NORMAL, 50.00),
		MANUTENCAO_DIFICIL(TipoOrdem.MANUTENCAO, Dificuldade.DIFICIL, 70.00),
		CONFIGURACAO_NORMAL(TipoOrdem.CONFIGURACAO, Dificuldade.NORMAL, 30.00),
		CONFIGURACAO_DIFICIL(TipoOrdem.CONFIGURACAO, Dificuldade.DIFICIL, 45.00),
		UPGRADE_NORMAL(TipoOrdem.UPGRADE, Dificuldade.NORMAL, 95.00),
		UPGRADE_DIFICIL(TipoOrdem.UPGRADE, Dificuldade.DIFICIL, 110.00),;
		
		private TipoOrdem tipoOrdem;
		private Dificuldade dificuldade;
		private double preco;
		
		PrecoBase(TipoOrdem tipoOrdem, Dificuldade dificuldade, double preco) {
			this.tipoOrdem = tipoOrdem;
			this.dificuldade = dificuldade;
			this.preco = preco;
		}

		public TipoOrdem getTipoOrdem() {
			return tipoOrdem;
		}

		public Dificuldade getDificuldade() {
			return dificuldade;
		}

		public double getPreco() {
			return preco;
		}
		
		public static PrecoBase getPrecoBase(TipoOrdem tipoOrdem, Dificuldade dificuldade) {
			for(PrecoBase precoBase: PrecoBase.values()) {
				if(precoBase.getTipoOrdem() == tipoOrdem &&
				   precoBase.getDificuldade() == dificuldade) {
					return precoBase;
				}
			}
			return null;
		}
	}
}