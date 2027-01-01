package it.unipv.sfw.model;
import java.time.LocalDate;

public class EventoInquinante {
	private String id;
	private Inquinante inquinante;
	private LocalDate data;
	private double lat, lon;
	private double areaDanneggiata; //in Km^2
	private boolean inZonaProtetta;
	private boolean risolto;
	
	public EventoInquinante(String id, LocalDate data, double lon, double lat, double areaDanneggiata, boolean inZonaProtetta, Inquinante inquinante) {
		this.id = id;
		this.inquinante = inquinante;
		this.data = data;
		this.lat = lat;
		this.lon = lon;
		this.areaDanneggiata = areaDanneggiata;
		this.inZonaProtetta = inZonaProtetta;
		this.risolto = false;
	}

	public String getId() {
		return id;
	}
	
	public Inquinante getInquinante() {
		return inquinante;
	}

	public LocalDate getData() {
		return data;
	}

	public double getLat() {
		return lat;
	}

	public double getLon() {
		return lon;
	}

	public double getAreaDanneggiata() {
		return areaDanneggiata;
	}

	public boolean isInZonaProtetta() {
		return inZonaProtetta;
	}

	public boolean isRisolto() {
		return risolto;
	}
	
	public void setRisolto(boolean risolto) {
		this.risolto = risolto;
	}
	
	public double getPriorita() {
		double gravita = 0.0;
		if(risolto == false) {
			gravita = (1 + areaDanneggiata/100.0) *(inquinante.getTossicita() + inquinante.getVelocitaDispersione());
		}
		if (inZonaProtetta == true) {
			gravita *= 2;
		}
		return Math.round(gravita * 100.0) / 100.0;	}
}
