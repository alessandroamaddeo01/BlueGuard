package it.unipv.sfw.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.Timer;

import it.unipv.sfw.model.CentraleOperativa;
import it.unipv.sfw.model.EventoInquinante;
import it.unipv.sfw.model.MezzoIntervento;
import it.unipv.sfw.model.NessunMezzoDisponibileException;
import it.unipv.sfw.view.BlueGuardView;

public class BlueGuardController {

	private CentraleOperativa model;
	private BlueGuardView view;

	public BlueGuardController(CentraleOperativa model, BlueGuardView view) {
		this.model = model;
		this.view = view;

		// Popola le liste nella View all'avvio
		aggiornaVista();

		// Collega le azioni ai pulsanti della View
		initController();
	}

	private void initController() {
		// Click su "Esegui Intervento"
		view.getBtnEseguiIntervento().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				eseguiIntervento();
			}
		});

		// Click su "Ricarica Mezzo Selezionato"
		view.getBtnRicaricaMezzo().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				ricaricaMezzo();
			}
		});
	}

	private void eseguiIntervento() {
		if (model.getListaPriorita().isEmpty()) {
			view.mostraInfo("Non ci sono emergenze in attesa!");
			return;
		}

		// Prendiamo il riferimento al primo evento prima che avviaIntervento() lo rimuova
		EventoInquinante evento = model.getListaPriorita().get(0);

		try {
			MezzoIntervento mezzo = model.avviaIntervento();
			if (mezzo == null) {
				return;
			}

			// Aggiorna SUBITO la GUI: ora il mezzo si vede come OCCUPATO
			aggiornaVista();

			// Calcola la durata in ms proporzionale a oreTotali (1 ora = 1 secondo)
			double ore = mezzo.oreTotali(evento);
			int durataMs = (int) (ore * 3000);

			// Al termine del timer, libera il mezzo e aggiorna la GUI
			Timer timer = new Timer(durataMs, new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					model.completaIntervento(mezzo);
					aggiornaVista();
				}
			});
			timer.setRepeats(false);
			timer.start();

		} catch (NessunMezzoDisponibileException ex) {
			// Se non c'è un mezzo idoneo/libero/con autonomia, apre il pop-up di errore
			view.mostraErrore(ex.getMessage());
		}
	}

	private void ricaricaMezzo() {
		int indice = view.getIndiceMezzoSelezionato();
		if (indice < 0) { // Perchè la JList restituisce -1 se non si seleziona nessuna riga prima di premere il pulsante
			view.mostraInfo("Seleziona prima un mezzo dalla lista!");
			return;
		}

		List<MezzoIntervento> mezzi = model.getListaMezzi();
		MezzoIntervento mezzo = mezzi.get(indice);

		if (!mezzo.isLibero()) {
			view.mostraErrore("Il mezzo selezionato è occupato e non può essere ricaricato ora.");
			return;
		}

		model.ricaricaMezzo(mezzo);
		aggiornaVista();
	}

	private void aggiornaVista() {
		view.aggiornaMezzi(model.getListaMezzi());
		view.aggiornaEventi(model.getListaPriorita());
		view.aggiornaStorico(model.getStoricoInterventi());
	}
}