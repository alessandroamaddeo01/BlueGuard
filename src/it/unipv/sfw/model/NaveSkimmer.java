package it.unipv.sfw.model;

public class NaveSkimmer extends MezzoIntervento implements Dissolvitore{
	private double portataAspirazione; //in Km^2/h
	private double litriCarburante;
	private double maxLitri;
	private static final double consumo_orario = 15.0;
	
	public NaveSkimmer(String id, double latMezzo, double lonMezzo, double velocita, double portataAspirazione, double maxLitriCarburante) {
		super(id, latMezzo, lonMezzo, velocita);
		this.portataAspirazione = portataAspirazione;
		this.litriCarburante = maxLitriCarburante;
		this.maxLitri = maxLitriCarburante;
	}
	
	@Override
	public double getAutonomia() {
		return litriCarburante;
	}
	
	@Override
	public double getAutonomiaMax() {
		return maxLitri;
	}

	@Override
	public boolean isCompatibile(Inquinante inquinante) {
		boolean comp = false;
		if(inquinante instanceof LiquidoChimico) comp = true;
		return comp;
	}
	
	public double dissolviSostanza(double areaDanneggiata) {
		double dissolvimento = areaDanneggiata/portataAspirazione;
		return dissolvimento;
	}
	
	@Override
	public double orePulizia(EventoInquinante evento) {
		return dissolviSostanza(evento.getAreaDanneggiata());
	}
	
	public double consumaCarburante(EventoInquinante evento) {
		litriCarburante -= oreTotali(evento) * consumo_orario;
		if(litriCarburante < 0) {
			litriCarburante = 0;
		}
		return litriCarburante;
	}
	
	public void pienoCarburante() {
		litriCarburante = maxLitri;
	}
	
	@Override
	public boolean haAutonomia(EventoInquinante evento) {
	    return litriCarburante >= oreTotali(evento) * consumo_orario;
	}

	@Override
	public void consumaRisorse(EventoInquinante evento) {
	    consumaCarburante(evento);
	}

	@Override
	public void ricaricaRisorse() {
	    pienoCarburante();
	}
}
