package it.unipv.sfw.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import it.unipv.sfw.model.BattelloEcologico;
import it.unipv.sfw.model.CentraleOperativa;
import it.unipv.sfw.model.DroneAcquatico;
import it.unipv.sfw.model.EventoInquinante;
import it.unipv.sfw.model.LiquidoChimico;
import it.unipv.sfw.model.MacroRifiuto;
import it.unipv.sfw.model.MicroRifiuto;
import it.unipv.sfw.model.NaveSkimmer;
import it.unipv.sfw.model.Operatore;
import it.unipv.sfw.model.TipoLiquido;
import it.unipv.sfw.model.TipoMacro;
import it.unipv.sfw.model.TipoMicro;
import it.unipv.sfw.model.ZonaMarina;

public class CentraleDAOInMemory implements CentraleDAO {

	@Override
	public List<CentraleOperativa> caricaCentrali() {
		List<CentraleOperativa> centrali = new ArrayList<>();


		// CENTRALE 01 - 15 mezzi (autonomia piena), 30 eventi

		CentraleOperativa c1 = new CentraleOperativa("CENTRALE-01", ZonaMarina.ARCIPELAGO_TOSCANO);
		c1.aggiungiOperatore(new Operatore("Alessandro", "pass0"));
		c1.aggiungiOperatore(new Operatore("Laura", "pass1"));

		// Mezzi Centrale 01
		c1.aggiungiMezzo(new DroneAcquatico("DRONE-01", 44.40, 8.93, 25.0, 5.0, 20.0));
		c1.aggiungiMezzo(new DroneAcquatico("DRONE-02", 44.42, 8.95, 25.0, 5.0, 20.0));
		c1.aggiungiMezzo(new DroneAcquatico("DRONE-03", 44.38, 8.91, 24.0, 5.0, 18.0));
		c1.aggiungiMezzo(new DroneAcquatico("DRONE-04", 44.41, 8.94, 25.5, 5.0, 21.0));
		c1.aggiungiMezzo(new DroneAcquatico("DRONE-05", 44.39, 8.92, 24.5, 5.0, 19.5));

		c1.aggiungiMezzo(new BattelloEcologico("BATTELLO-01", 44.35, 8.90, 20.0, 10.0, 8.0, 200.0));
		c1.aggiungiMezzo(new BattelloEcologico("BATTELLO-02", 44.37, 8.92, 22.0, 10.0, 8.0, 220.0));
		c1.aggiungiMezzo(new BattelloEcologico("BATTELLO-03", 44.33, 8.88, 19.0, 10.0, 8.0, 190.0));
		c1.aggiungiMezzo(new BattelloEcologico("BATTELLO-04", 44.36, 8.89, 21.0, 10.0, 8.0, 205.0));
		c1.aggiungiMezzo(new BattelloEcologico("BATTELLO-05", 44.34, 8.91, 20.5, 10.0, 8.0, 215.0));

		c1.aggiungiMezzo(new NaveSkimmer("SKIMMER-01", 44.30, 8.85, 18.0, 15.0, 300.0));
		c1.aggiungiMezzo(new NaveSkimmer("SKIMMER-02", 44.28, 8.82, 17.5, 15.0, 280.0));
		c1.aggiungiMezzo(new NaveSkimmer("SKIMMER-03", 44.31, 8.86, 18.5, 15.0, 310.0));
		c1.aggiungiMezzo(new NaveSkimmer("SKIMMER-04", 44.29, 8.84, 17.0, 15.0, 290.0));
		c1.aggiungiMezzo(new NaveSkimmer("SKIMMER-05", 44.32, 8.87, 19.0, 15.0, 305.0));

		// Eventi Centrale 01
		c1.aggiungiEvento(new EventoInquinante("EVT-01", LocalDate.now(), 8.95, 44.41, 25.0, true, new MicroRifiuto(TipoMicro.PELLET, 18.5)));
		c1.aggiungiEvento(new EventoInquinante("EVT-02", LocalDate.now(), 8.91, 44.36, 30.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-03", LocalDate.now(), 8.88, 44.32, 35.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-04", LocalDate.now(), 8.94, 44.40, 22.0, true, new MicroRifiuto(TipoMicro.PELLET, 24.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-05", LocalDate.now(), 8.89, 44.34, 28.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-06", LocalDate.now(), 8.86, 44.31, 40.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-07", LocalDate.now(), 8.96, 44.43, 19.0, false, new MicroRifiuto(TipoMicro.PELLET, 12.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-08", LocalDate.now(), 8.92, 44.39, 32.0, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-09", LocalDate.now(), 8.84, 44.29, 45.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-10", LocalDate.now(), 8.93, 44.40, 27.5, true, new MicroRifiuto(TipoMicro.PELLET, 19.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-11", LocalDate.now(), 8.95, 44.42, 31.0, true, new MicroRifiuto(TipoMicro.PELLET, 21.5)));
		c1.aggiungiEvento(new EventoInquinante("EVT-12", LocalDate.now(), 8.90, 44.37, 26.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-13", LocalDate.now(), 8.87, 44.33, 38.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-14", LocalDate.now(), 8.94, 44.41, 20.0, true, new MicroRifiuto(TipoMicro.PELLET, 16.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-15", LocalDate.now(), 8.92, 44.38, 29.0, false, new MicroRifiuto(TipoMicro.PELLET, 14.5)));
		c1.aggiungiEvento(new EventoInquinante("EVT-16", LocalDate.now(), 8.89, 44.35, 34.0, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-17", LocalDate.now(), 8.85, 44.30, 42.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-18", LocalDate.now(), 8.96, 44.42, 24.0, false, new MicroRifiuto(TipoMicro.PELLET, 11.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-19", LocalDate.now(), 8.91, 44.39, 26.5, true, new MicroRifiuto(TipoMicro.PELLET, 17.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-20", LocalDate.now(), 8.88, 44.35, 33.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-21", LocalDate.now(), 8.85, 44.31, 39.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-22", LocalDate.now(), 8.93, 44.41, 23.0, false, new MicroRifiuto(TipoMicro.PELLET, 15.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-23", LocalDate.now(), 8.90, 44.36, 31.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-24", LocalDate.now(), 8.83, 44.28, 46.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-25", LocalDate.now(), 8.95, 44.40, 21.5, true, new MicroRifiuto(TipoMicro.PELLET, 22.0)));
		c1.aggiungiEvento(new EventoInquinante("EVT-26", LocalDate.now(), 8.89, 44.33, 29.5, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-27", LocalDate.now(), 8.86, 44.30, 41.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c1.aggiungiEvento(new EventoInquinante("EVT-28", LocalDate.now(), 8.94, 44.42, 28.0, true, new MicroRifiuto(TipoMicro.PELLET, 19.5)));
		c1.aggiungiEvento(new EventoInquinante("EVT-29", LocalDate.now(), 8.92, 44.37, 35.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c1.aggiungiEvento(new EventoInquinante("EVT-30", LocalDate.now(), 8.84, 44.29, 43.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));

		
		// CENTRALE 02 - 15 mezzi (autonomia piena), 30 eventi
		
		CentraleOperativa c2 = new CentraleOperativa("CENTRALE-02", ZonaMarina.ARCIPELAGO_TOSCANO);
		c2.aggiungiOperatore(new Operatore("Sofia", "pass2"));
		c2.aggiungiOperatore(new Operatore("Sara", "pass3"));

		// Mezzi Centrale 02
		c2.aggiungiMezzo(new DroneAcquatico("DRONE-06", 45.10, 9.20, 25.0, 5.0, 20.0));
		c2.aggiungiMezzo(new DroneAcquatico("DRONE-07", 45.12, 9.22, 26.0, 5.0, 24.0));
		c2.aggiungiMezzo(new DroneAcquatico("DRONE-08", 45.09, 9.19, 23.0, 5.0, 19.5));
		c2.aggiungiMezzo(new DroneAcquatico("DRONE-09", 45.11, 9.21, 24.5, 5.0, 21.0));
		c2.aggiungiMezzo(new DroneAcquatico("DRONE-10", 45.13, 9.23, 25.5, 5.0, 22.0));

		c2.aggiungiMezzo(new BattelloEcologico("BATTELLO-06", 45.12, 9.25, 20.0, 10.0, 8.0, 180.0));
		c2.aggiungiMezzo(new BattelloEcologico("BATTELLO-07", 45.14, 9.27, 21.0, 10.0, 8.0, 210.0));
		c2.aggiungiMezzo(new BattelloEcologico("BATTELLO-08", 45.13, 9.24, 19.5, 10.0, 8.0, 195.0));
		c2.aggiungiMezzo(new BattelloEcologico("BATTELLO-09", 45.15, 9.26, 21.5, 10.0, 8.0, 220.0));
		c2.aggiungiMezzo(new BattelloEcologico("BATTELLO-10", 45.11, 9.23, 20.5, 10.0, 8.0, 200.0));

		c2.aggiungiMezzo(new NaveSkimmer("SKIMMER-06", 45.08, 9.18, 18.0, 15.0, 280.0));
		c2.aggiungiMezzo(new NaveSkimmer("SKIMMER-07", 45.06, 9.15, 19.0, 15.0, 310.0));
		c2.aggiungiMezzo(new NaveSkimmer("SKIMMER-08", 45.05, 9.14, 17.0, 15.0, 260.0));
		c2.aggiungiMezzo(new NaveSkimmer("SKIMMER-09", 45.07, 9.16, 18.5, 15.0, 295.0));
		c2.aggiungiMezzo(new NaveSkimmer("SKIMMER-10", 45.09, 9.17, 17.5, 15.0, 275.0));

		// Eventi Centrale 02
		c2.aggiungiEvento(new EventoInquinante("EVT-31", LocalDate.now(), 9.22, 45.12, 22.0, true, new MicroRifiuto(TipoMicro.PELLET, 14.0)));
		c2.aggiungiEvento(new EventoInquinante("EVT-32", LocalDate.now(), 9.24, 45.15, 28.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-33", LocalDate.now(), 9.18, 45.08, 36.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-34", LocalDate.now(), 9.21, 45.11, 25.0, true, new MicroRifiuto(TipoMicro.PELLET, 18.2)));
		c2.aggiungiEvento(new EventoInquinante("EVT-35", LocalDate.now(), 9.26, 45.16, 30.5, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-36", LocalDate.now(), 9.16, 45.07, 41.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-37", LocalDate.now(), 9.23, 45.13, 21.0, false, new MicroRifiuto(TipoMicro.PELLET, 15.4)));
		c2.aggiungiEvento(new EventoInquinante("EVT-38", LocalDate.now(), 9.20, 45.10, 33.0, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-39", LocalDate.now(), 9.19, 45.09, 27.0, true, new MicroRifiuto(TipoMicro.PELLET, 20.0)));
		c2.aggiungiEvento(new EventoInquinante("EVT-40", LocalDate.now(), 9.22, 45.13, 24.5, true, new MicroRifiuto(TipoMicro.PELLET, 17.5)));
		c2.aggiungiEvento(new EventoInquinante("EVT-41", LocalDate.now(), 9.17, 45.08, 39.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-42", LocalDate.now(), 9.25, 45.14, 31.0, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-43", LocalDate.now(), 9.20, 45.11, 26.0, false, new MicroRifiuto(TipoMicro.PELLET, 13.0)));
		c2.aggiungiEvento(new EventoInquinante("EVT-44", LocalDate.now(), 9.15, 45.06, 44.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-45", LocalDate.now(), 9.24, 45.13, 23.5, true, new MicroRifiuto(TipoMicro.PELLET, 16.0)));
		c2.aggiungiEvento(new EventoInquinante("EVT-46", LocalDate.now(), 9.27, 45.15, 29.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-47", LocalDate.now(), 9.16, 45.08, 38.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-48", LocalDate.now(), 9.21, 45.12, 20.5, false, new MicroRifiuto(TipoMicro.PELLET, 12.5)));
		c2.aggiungiEvento(new EventoInquinante("EVT-49", LocalDate.now(), 9.25, 45.16, 32.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-50", LocalDate.now(), 9.14, 45.05, 45.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-51", LocalDate.now(), 9.22, 45.10, 26.5, true, new MicroRifiuto(TipoMicro.PELLET, 21.0)));
		c2.aggiungiEvento(new EventoInquinante("EVT-52", LocalDate.now(), 9.23, 45.14, 34.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-53", LocalDate.now(), 9.17, 45.07, 40.5, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-54", LocalDate.now(), 9.20, 45.12, 24.0, true, new MicroRifiuto(TipoMicro.PELLET, 19.0)));
		c2.aggiungiEvento(new EventoInquinante("EVT-55", LocalDate.now(), 9.26, 45.13, 30.0, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-56", LocalDate.now(), 9.15, 45.07, 42.5, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-57", LocalDate.now(), 9.19, 45.11, 22.5, false, new MicroRifiuto(TipoMicro.PELLET, 14.5)));
		c2.aggiungiEvento(new EventoInquinante("EVT-58", LocalDate.now(), 9.24, 45.16, 28.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c2.aggiungiEvento(new EventoInquinante("EVT-59", LocalDate.now(), 9.18, 45.09, 37.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c2.aggiungiEvento(new EventoInquinante("EVT-60", LocalDate.now(), 9.21, 45.10, 27.5, true, new MicroRifiuto(TipoMicro.PELLET, 18.0)));


		// CENTRALE 03 - 15 mezzi (autonomia piena), 30 eventi

		CentraleOperativa c3 = new CentraleOperativa("CENTRALE-03", ZonaMarina.ARCIPELAGO_TOSCANO);
		c3.aggiungiOperatore(new Operatore("Maria", "pass4"));
		c3.aggiungiOperatore(new Operatore("Luigi", "pass5"));

		// Mezzi Centrale 03
		c3.aggiungiMezzo(new DroneAcquatico("DRONE-11", 43.70, 10.20, 25.0, 5.0, 22.0));
		c3.aggiungiMezzo(new DroneAcquatico("DRONE-12", 43.71, 10.21, 24.0, 5.0, 19.0));
		c3.aggiungiMezzo(new DroneAcquatico("DRONE-13", 43.69, 10.19, 25.0, 5.0, 21.0));
		c3.aggiungiMezzo(new DroneAcquatico("DRONE-14", 43.72, 10.22, 24.5, 5.0, 20.0));
		c3.aggiungiMezzo(new DroneAcquatico("DRONE-15", 43.68, 10.18, 26.0, 5.0, 23.0));

		c3.aggiungiMezzo(new BattelloEcologico("BATTELLO-11", 43.72, 10.22, 20.0, 10.0, 8.0, 210.0));
		c3.aggiungiMezzo(new BattelloEcologico("BATTELLO-12", 43.74, 10.24, 21.5, 10.0, 8.0, 195.0));
		c3.aggiungiMezzo(new BattelloEcologico("BATTELLO-13", 43.73, 10.23, 20.5, 10.0, 8.0, 230.0));
		c3.aggiungiMezzo(new BattelloEcologico("BATTELLO-14", 43.71, 10.21, 19.5, 10.0, 8.0, 205.0));
		c3.aggiungiMezzo(new BattelloEcologico("BATTELLO-15", 43.75, 10.25, 22.0, 10.0, 8.0, 215.0));

		c3.aggiungiMezzo(new NaveSkimmer("SKIMMER-11", 43.68, 10.18, 18.0, 15.0, 320.0));
		c3.aggiungiMezzo(new NaveSkimmer("SKIMMER-12", 43.66, 10.16, 19.0, 15.0, 290.0));
		c3.aggiungiMezzo(new NaveSkimmer("SKIMMER-13", 43.67, 10.17, 17.5, 15.0, 285.0));
		c3.aggiungiMezzo(new NaveSkimmer("SKIMMER-14", 43.65, 10.15, 18.5, 15.0, 305.0));
		c3.aggiungiMezzo(new NaveSkimmer("SKIMMER-15", 43.69, 10.19, 18.0, 15.0, 295.0));

		// Eventi Centrale 03
		c3.aggiungiEvento(new EventoInquinante("EVT-61", LocalDate.now(), 10.21, 43.71, 35.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-62", LocalDate.now(), 10.19, 43.69, 24.0, true, new MicroRifiuto(TipoMicro.PELLET, 16.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-63", LocalDate.now(), 10.23, 43.73, 29.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-64", LocalDate.now(), 10.20, 43.70, 21.0, true, new MicroRifiuto(TipoMicro.PELLET, 18.0)));
		c3.aggiungiEvento(new EventoInquinante("EVT-65", LocalDate.now(), 10.24, 43.74, 38.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-66", LocalDate.now(), 10.17, 43.67, 27.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-67", LocalDate.now(), 10.22, 43.72, 23.0, false, new MicroRifiuto(TipoMicro.PELLET, 20.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-68", LocalDate.now(), 10.18, 43.68, 42.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-69", LocalDate.now(), 10.21, 43.70, 26.0, true, new MicroRifiuto(TipoMicro.PELLET, 15.0)));
		c3.aggiungiEvento(new EventoInquinante("EVT-70", LocalDate.now(), 10.20, 43.71, 28.0, true, new MicroRifiuto(TipoMicro.PELLET, 19.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-71", LocalDate.now(), 10.23, 43.72, 31.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-72", LocalDate.now(), 10.16, 43.66, 44.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-73", LocalDate.now(), 10.19, 43.70, 22.5, false, new MicroRifiuto(TipoMicro.PELLET, 14.0)));
		c3.aggiungiEvento(new EventoInquinante("EVT-74", LocalDate.now(), 10.22, 43.73, 33.0, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-75", LocalDate.now(), 10.17, 43.68, 37.5, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-76", LocalDate.now(), 10.20, 43.69, 25.0, false, new MicroRifiuto(TipoMicro.PELLET, 17.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-77", LocalDate.now(), 10.24, 43.73, 30.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-78", LocalDate.now(), 10.15, 43.65, 43.5, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-79", LocalDate.now(), 10.21, 43.72, 23.5, true, new MicroRifiuto(TipoMicro.PELLET, 13.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-80", LocalDate.now(), 10.25, 43.75, 32.0, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-81", LocalDate.now(), 10.18, 43.67, 40.0, false, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-82", LocalDate.now(), 10.22, 43.70, 27.0, true, new MicroRifiuto(TipoMicro.PELLET, 22.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-83", LocalDate.now(), 10.23, 43.74, 29.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-84", LocalDate.now(), 10.16, 43.67, 41.5, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-85", LocalDate.now(), 10.19, 43.71, 20.0, false, new MicroRifiuto(TipoMicro.PELLET, 15.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-86", LocalDate.now(), 10.24, 43.72, 34.5, true, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-87", LocalDate.now(), 10.17, 43.66, 39.5, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));
		c3.aggiungiEvento(new EventoInquinante("EVT-88", LocalDate.now(), 10.20, 43.70, 24.5, true, new MicroRifiuto(TipoMicro.PELLET, 18.5)));
		c3.aggiungiEvento(new EventoInquinante("EVT-89", LocalDate.now(), 10.23, 43.71, 31.5, false, new MacroRifiuto(TipoMacro.EWASTE)));
		c3.aggiungiEvento(new EventoInquinante("EVT-90", LocalDate.now(), 10.18, 43.68, 45.0, true, new LiquidoChimico(TipoLiquido.PESTICIDI)));

		centrali.add(c1);
		centrali.add(c2);
		centrali.add(c3);

		return centrali;
	}
}