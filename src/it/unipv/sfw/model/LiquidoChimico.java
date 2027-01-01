package it.unipv.sfw.model;

public class LiquidoChimico extends Inquinante{
	private TipoLiquido tipo;
	
	public LiquidoChimico(TipoLiquido tipo) {
		super();
		this.tipo = tipo;
	}
	
	@Override
	public double getTossicita() {
		double tossicita = switch(tipo) {
		case PESTICIDI -> 9.5;
		case PETROLIO -> 8.5;
		case METALLI -> 9.0;
		};
		return tossicita;
	}
	
	@Override
	public double getVelocitaDispersione() {
		double vel = switch(tipo) {
		case PESTICIDI -> 8.0; //si sciolgono subito in acqua
		case PETROLIO -> 9.5; //si allarga velocemente
		case METALLI -> 3.5; //sono pesanti
		};
		return vel;
	}

	public TipoLiquido getTipo() {
		return tipo;
	}
	
	@Override
	public String toString() {
	    return "Liquido Chimico (" + tipo + ")";
	}
	
}
