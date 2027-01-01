package it.unipv.sfw.model;

public class DroneAcquatico extends MezzoIntervento implements Filtratore{
	private double portataFiltraggio; //in Km^2/h
	private double oreAutonomia;
	private final double autonomiaMax;
	
	public DroneAcquatico(String id, double latMezzo, double lonMezzo, double velocita,double portataFiltraggio, double oreAutonomia) {
		super(id, latMezzo, lonMezzo, velocita);
		this.portataFiltraggio = portataFiltraggio;
		this.oreAutonomia = oreAutonomia;
		this.autonomiaMax = oreAutonomia;
	}
	
	@Override
	public double getAutonomia() {
		return oreAutonomia;
	}
	
	@Override
	public double getAutonomiaMax() {
		return autonomiaMax;
	}

	
	@Override
	public boolean isCompatibile(Inquinante inquinante) {
		boolean comp = false;
		if(inquinante instanceof MicroRifiuto) {
			comp = true;
		}
		return comp;
	}
	
	public double filtraAcqua(double areaDanneggiata) {
		double filtraggio = areaDanneggiata/portataFiltraggio;
		return filtraggio;
	}
	
	@Override
	public double orePulizia(EventoInquinante evento) {
		return filtraAcqua(evento.getAreaDanneggiata());
	}
	
	public double consumaBatteria(EventoInquinante evento) {
		oreAutonomia -= oreTotali(evento);
		if(oreAutonomia < 0) 
			oreAutonomia = 0;
		return oreAutonomia;
	}
	
	public void ricaricaBatteria() {
		oreAutonomia = autonomiaMax;
	}
	
	@Override
	public boolean haAutonomia(EventoInquinante evento) {
	    return oreAutonomia >= oreTotali(evento);
	}

	@Override
	public void consumaRisorse(EventoInquinante evento) {
	    consumaBatteria(evento);
	}

	@Override
	public void ricaricaRisorse() {
	    ricaricaBatteria();
	}
}
