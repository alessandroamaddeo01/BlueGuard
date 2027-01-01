package it.unipv.sfw.model;

public class MicroRifiuto extends Inquinante{
	private TipoMicro tipo;
	private double concentrazione;
	
	public MicroRifiuto(TipoMicro tipo, double concentrazione) {
		super();
		this.tipo = tipo;
		this.concentrazione = concentrazione;
	}
	
	@Override
	public double getTossicita() {
		double tossicita = switch (tipo) {
		case MICROPLASTICHE -> 6.0 * (1 + concentrazione / 100.0);
		case PELLET -> 5.5 * (1 + concentrazione / 100.0);
		};
		return tossicita;
	}
	
	@Override
	public double getVelocitaDispersione() {
		double vel = switch (tipo) {
		case MICROPLASTICHE -> 8.5 * (1 + concentrazione / 100.0);
		case PELLET -> 7.5 * (1 + concentrazione / 100.0); 
		};
		return vel;
	}

	public TipoMicro getTipo() {
		return tipo;
	}
	
	public double getConcentrazione() {
		return concentrazione;
	}
	
	@Override
	public String toString() {
	    return "Micro Rifiuto (" + tipo + ", conc: " + concentrazione + ")";
	}
}
