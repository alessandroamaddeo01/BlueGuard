package it.unipv.sfw.model;

public class MacroRifiuto extends Inquinante{
	private TipoMacro tipo;
	
	public MacroRifiuto(TipoMacro tipo) {
		super();
		this.tipo = tipo;
	}
	
	@Override
	public double getTossicita() {
		double tossicita = switch(tipo){
		case RETE_FANTASMA -> 6.5; //rischio per fauna
		case PLASTICA -> 4.5; //poco tossica
		case EWASTE -> 8.0; //rilascia sostanze
		};
		return tossicita;
	}
	
	@Override
	public double getVelocitaDispersione() {
		double vel = switch(tipo){
		case RETE_FANTASMA -> 4.0; //non si muove velocemente
		case PLASTICA -> 6.5; //si sposta molto
		case EWASTE -> 2.0; //affonda
		};
		return vel;
	}

	public TipoMacro getTipo() {
		return tipo;
	}
	
	@Override
	public String toString() {
	    return "Macro Rifiuto (" + tipo + ")";
	}
}
