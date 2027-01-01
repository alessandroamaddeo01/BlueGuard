package it.unipv.sfw.model;

public class BattelloEcologico extends MezzoIntervento implements Raccoglitore, Dissolvitore{
	private double capacitaRaccolta; //in Km^2
	private double portataAspirazione; //in Km^2
	private double litriCarburante;
	private double maxLitri;
	private static final double consumo_orario = 15.0;

	public BattelloEcologico(String id, double latMezzo, double lonMezzo, double velocita, double capacitaRaccolta, double portataAspirazione, double litriCarburante){
		super(id, latMezzo, lonMezzo, velocita);
		this.capacitaRaccolta = capacitaRaccolta;
		this.portataAspirazione = portataAspirazione;
		this.litriCarburante = litriCarburante;
		this.maxLitri = litriCarburante;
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
		if(inquinante instanceof LiquidoChimico || inquinante instanceof MacroRifiuto)
			comp = true;
		return comp;
	}
	
	public double dissolviSostanza(double areaDanneggiata) {
		return areaDanneggiata / portataAspirazione;
	}

	public double raccogliRifiuti(double areaDanneggiata) {
		return areaDanneggiata / capacitaRaccolta;
	}
	
	@Override
	public double orePulizia(EventoInquinante evento) {
		if(evento.getInquinante() instanceof LiquidoChimico) {
			return dissolviSostanza(evento.getAreaDanneggiata());
		} else if (evento.getInquinante() instanceof MacroRifiuto) {
			return raccogliRifiuti(evento.getAreaDanneggiata());
		}
		return 0;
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
