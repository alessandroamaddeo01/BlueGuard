package it.unipv.sfw.model;

public abstract class MezzoIntervento {
	private String id;
	private boolean libero;
	private double latMezzo, lonMezzo;
	private double velocita; //in km/h
	
	public MezzoIntervento(String id, double latMezzo, double lonMezzo, double velocita) {
		this.id = id;
		this.libero = true;
		this.latMezzo = latMezzo;
		this.lonMezzo = lonMezzo;
		this.velocita = velocita;
	}
	
	public boolean isLibero() {
		return libero;
	}
	
	public void setLibero(boolean disponibile) {
		this.libero = disponibile;
	}
	
	public abstract double getAutonomia();
	
	public abstract double getAutonomiaMax();
	
	public abstract boolean isCompatibile(Inquinante inquinante);
	
	public void setPosizione(double latNecessaria, double lonNecessaria){
		this.latMezzo = latNecessaria;
		this.lonMezzo = lonNecessaria;
	}

	public String getId() {
		return id;
	}

	public double getLatMezzo() {
		return latMezzo;
	}

	public double getLonMezzo() {
		return lonMezzo;
	}
	
	public double getVelocita() {
		return velocita;
	}
	
	public abstract boolean haAutonomia(EventoInquinante evento);

	public abstract void consumaRisorse(EventoInquinante evento);

	public abstract void ricaricaRisorse();

	public double oreViaggio(EventoInquinante evento) {
		double distanza = Math.hypot(evento.getLon()-lonMezzo, evento.getLat()-latMezzo);
		double tempo = (distanza*111.0)/velocita; //converto i gradi in km
		return tempo;
	}
	
	public abstract double orePulizia(EventoInquinante evento);
	
	public double oreTotali(EventoInquinante evento) {
		double tempo1 = oreViaggio(evento);
		double tempo2 = orePulizia(evento);
		double tempoTot = tempo1+tempo2;
		return tempoTot;
	}
}
