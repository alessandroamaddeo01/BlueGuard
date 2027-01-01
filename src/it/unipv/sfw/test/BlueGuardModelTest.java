package it.unipv.sfw.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import it.unipv.sfw.model.*;

class BlueGuardModelTest {
	
	@Test
	void testLoginOperatore() {
		CentraleOperativa centrale = new CentraleOperativa("CENTRALE-T5", ZonaMarina.STRETTO_DI_MESSINA); // sostituisci con il tuo valore
		Operatore op = new Operatore("admin", "blueguard123");
		centrale.aggiungiOperatore(op);

		assertTrue(centrale.login("admin", "blueguard123"));
		assertFalse(centrale.login("admin", "sbagliata"));
		assertFalse(centrale.login("utenteInesistente", "blueguard123"));
	}

	@Test
	void testPrioritaZonaProtetta() {
		MicroRifiuto inq = new MicroRifiuto(TipoMicro.MICROPLASTICHE, 10.0);
		
		EventoInquinante normale = new EventoInquinante(
				"EVT-1", LocalDate.now(), 8.9, 44.4, 10.0, false, inq);
		EventoInquinante protetto = new EventoInquinante(
				"EVT-2", LocalDate.now(), 8.9, 44.4, 10.0, true, inq);

		// La priorità in zona protetta deve essere esattamente il doppio
		assertEquals(normale.getPriorita() * 2, protetto.getPriorita(), 0.001);
	}

	@Test
	void testCompatibilitaMezzi() {
		EventoInquinante micro = new EventoInquinante(
				"EVT-M", LocalDate.now(), 8.9, 44.4, 5.0, false,
				new MicroRifiuto(TipoMicro.MICROPLASTICHE, 10.0));

		EventoInquinante liquido = new EventoInquinante(
				"EVT-L", LocalDate.now(), 8.9, 44.4, 5.0, false,
				new LiquidoChimico(TipoLiquido.METALLI));

		DroneAcquatico drone = new DroneAcquatico("DRONE-T1", 44.4, 8.9, 15.0, 5.0, 20.0);
		BattelloEcologico battello = new BattelloEcologico("BAT-T1", 44.4, 8.9, 25.0, 500.0, 100.0, 200.0);
		
		// Il drone deve gestire i micro-rifiuti, ma non i liquidi chimici
		assertTrue(drone.isCompatibile(micro.getInquinante()));
		assertFalse(drone.isCompatibile(liquido.getInquinante()));

		// Il battello ecologico deve gestire i liquidi chimici
		assertTrue(battello.isCompatibile(liquido.getInquinante()));
	}

	@Test
	void testConsumoERicaricaMezzo() {
		EventoInquinante micro = new EventoInquinante(
				"EVT-M", LocalDate.now(), 8.95, 44.41, 10.0, false,
				new MicroRifiuto(TipoMicro.MICROPLASTICHE, 15.0));

		DroneAcquatico drone = new DroneAcquatico("DRONE-T2", 44.38, 8.95, 18.0, 8.0, 30.0);
		double autonomiaIniziale = drone.getAutonomia();

		drone.consumaRisorse(micro);
		assertTrue(drone.getAutonomia() < autonomiaIniziale);

		drone.ricaricaRisorse();
		assertEquals(autonomiaIniziale, drone.getAutonomia(), 0.001);
	}

	@Test
	void testEsecuzioneInterventoCentrale() throws NessunMezzoDisponibileException {
		CentraleOperativa centrale = new CentraleOperativa("CENTRALE-T1", ZonaMarina.LAGUNA_DI_VENEZIA);
		DroneAcquatico drone = new DroneAcquatico("DRONE-01", 44.40, 
				8.90, 12.0, 6.0, 15.0);		EventoInquinante micro = new EventoInquinante(
				"EVT-01", LocalDate.now(), 8.91, 44.41, 5.0, true,
				new MicroRifiuto(TipoMicro.MICROPLASTICHE, 10.0));

		centrale.aggiungiMezzo(drone);
		centrale.aggiungiEvento(micro);

		centrale.avviaIntervento();

		assertTrue(micro.isRisolto());
	}
	
	@Test
	void testEccezioneNessunMezzo() {
		CentraleOperativa centrale = new CentraleOperativa("CENTRALE-T2", ZonaMarina.GOLFO_DI_GENOVA);
		EventoInquinante micro = new EventoInquinante(
				"EVT-ERR", LocalDate.now(), 8.91, 44.41, 5.0, true,
				new MicroRifiuto(TipoMicro.MICROPLASTICHE, 10.0));

		centrale.aggiungiEvento(micro);

		// Nessun mezzo aggiunto: deve lanciare NessunMezzoDisponibileException
		assertThrows(NessunMezzoDisponibileException.class, () -> centrale.avviaIntervento());
	}

	@Test
	void testOrdinePriorita() {
		CentraleOperativa centrale = new CentraleOperativa("CENTRALE-T3", ZonaMarina.COSTA_SMERALDA);
		MicroRifiuto inq = new MicroRifiuto(TipoMicro.MICROPLASTICHE, 10.0);

		EventoInquinante normale = new EventoInquinante(
				"EVT-NORM", LocalDate.now(), 8.9, 44.4, 10.0, false, inq);
		EventoInquinante protetto = new EventoInquinante(
				"EVT-PROT", LocalDate.now(), 8.9, 44.4, 10.0, true, inq);

		// Aggiungo prima il meno prioritario, poi il più prioritario
		centrale.aggiungiEvento(normale);
		centrale.aggiungiEvento(protetto);

		// In cima alla coda ci deve essere quello in zona protetta
		assertEquals(protetto, centrale.getListaPriorita().get(0));
	}

	@Test
	void testAggiuntaEventoRisolto() {
		CentraleOperativa centrale = new CentraleOperativa("CENTRALE-T4", ZonaMarina.LAGUNA_DI_VENEZIA);
		EventoInquinante risolto = new EventoInquinante(
				"EVT-OK", LocalDate.now(), 8.9, 44.4, 10.0, false,
				new MicroRifiuto(TipoMicro.MICROPLASTICHE, 10.0));
		risolto.setRisolto(true);

		centrale.aggiungiEvento(risolto);

		assertTrue(centrale.getListaPriorita().isEmpty());
	}
}