package it.unipv.sfw.model;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CentraleOperativa {
	
	private String id;
	private ZonaMarina areaCompetenza;
	private ArrayList<MezzoIntervento> listaMezzi;
	private ArrayList<EventoInquinante> listaPriorita;
	private ArrayList<String> storicoInterventi;
	private ArrayList<Operatore> listaOperatori;
	
	public CentraleOperativa(String id, ZonaMarina areaCompetenza) {
		this.id = id;
		this.areaCompetenza = areaCompetenza;
		this.listaPriorita= new ArrayList<>();
		this.listaMezzi = new ArrayList<>();
		this.storicoInterventi = new ArrayList<>();
		this.listaOperatori = new ArrayList<>();
		}

	public String getId() {
		return id;
	}
	
	public ZonaMarina getAreaCompetenza() {
		return areaCompetenza;
	}
	
	public void aggiungiOperatore(Operatore operatore) {
		if (operatore == null || listaOperatori.contains(operatore)) {
			return;
		}
		listaOperatori.add(operatore);
	}

	public boolean login(String username, String password) {
		if (username == null || password == null) {
			return false;
		}
		for (Operatore op : listaOperatori) {
			if (op.verificaCredenziali(username, password)) {
				return true;
			}
		}
		return false;
	}
	
	public void aggiungiEvento(EventoInquinante evento) {
	    if (evento == null || evento.isRisolto()) {
	        return;
	    }

	    for (int i = 0; i < listaPriorita.size(); i++) {
	        if (evento.getPriorita() > listaPriorita.get(i).getPriorita()) {
	            listaPriorita.add(i, evento);
	            return;
	        }
	    }

	    listaPriorita.add(evento);
	}
	
	public void aggiungiMezzo(MezzoIntervento mezzo) {
		if(mezzo == null || listaMezzi.contains(mezzo)) {
			return;
		}
		
		listaMezzi.add(mezzo);
	}
	
	public MezzoIntervento assegnaMezzo(EventoInquinante evento) throws NessunMezzoDisponibileException {
		if (evento == null) {
			throw new IllegalArgumentException("Evento non valido");
		}
		
		MezzoIntervento migliore = null;
		double distanzaMinima = Double.MAX_VALUE;
		
		for (int i = 0; i < listaMezzi.size(); i++) {
			MezzoIntervento mezzo = listaMezzi.get(i);
			if (mezzo.isLibero() && mezzo.isCompatibile(evento.getInquinante()) && mezzo.haAutonomia(evento)) {
				double distanza = calcolaDistanza(mezzo, evento);
				if (distanza < distanzaMinima) {
					distanzaMinima = distanza;
					migliore = mezzo;
				}
			}
		}
		
		if (migliore == null) {
			throw new NessunMezzoDisponibileException("Mezzo idoneo non trovato per l'emergenza " + evento.getId());
		}
		
		migliore.setLibero(false);
		return migliore;
	}
	
	private double calcolaDistanza(MezzoIntervento mezzo, EventoInquinante evento) {
		double dLat = mezzo.getLatMezzo() - evento.getLat();
		double dLon = mezzo.getLonMezzo() - evento.getLon();
		return Math.sqrt(dLat * dLat + dLon * dLon);
	}
	
	private void aggiungiNelloStorico(EventoInquinante evento, MezzoIntervento mezzo) {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataFormattata = evento.getData().format(fmt);
		
		String s = dataFormattata + " — Bonifica " + evento.getId() 
				+ " completata da " + mezzo.getId();
		storicoInterventi.add(s);
	}
	
	
	public MezzoIntervento avviaIntervento() throws NessunMezzoDisponibileException {
		if (listaPriorita.isEmpty()) {
			return null;
		}
		
		EventoInquinante evento = listaPriorita.get(0);
		MezzoIntervento mezzo = assegnaMezzo(evento); // imposta già libero = false
		mezzo.consumaRisorse(evento);
		evento.setRisolto(true);
		listaPriorita.remove(0);
		aggiungiNelloStorico(evento, mezzo);
		return mezzo;
	}
	
	public void completaIntervento(MezzoIntervento mezzo) {
		if (mezzo != null) {
			mezzo.setLibero(true);
		}
	}
	
	public void ricaricaMezzo(MezzoIntervento mezzo) {
		if (mezzo != null && mezzo.isLibero()) {
			mezzo.ricaricaRisorse();
		}
	}
	
	public List<MezzoIntervento> getListaMezzi() {
	    return Collections.unmodifiableList(listaMezzi);
	}

	public List<EventoInquinante> getListaPriorita() {
	    return Collections.unmodifiableList(listaPriorita);
	}

	public List<String> getStoricoInterventi() {
	    return Collections.unmodifiableList(storicoInterventi);
	}
}
