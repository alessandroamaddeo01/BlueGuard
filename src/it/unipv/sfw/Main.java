package it.unipv.sfw;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import it.unipv.sfw.controller.BlueGuardController;
import it.unipv.sfw.dao.CentraleDAO;
import it.unipv.sfw.dao.CentraleDAOInMemory;
import it.unipv.sfw.model.CentraleOperativa;
import it.unipv.sfw.view.BlueGuardView;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {

				CentraleDAO dao = new CentraleDAOInMemory();
				List<CentraleOperativa> centrali = dao.caricaCentrali();

				// Prepara i nomi per il menu a tendina
				String[] nomiCentrali = new String[centrali.size()];
				for (int i = 0; i < centrali.size(); i++) {
					nomiCentrali[i] = centrali.get(i).getId();
				}

				String scelta = (String) JOptionPane.showInputDialog(
						null,
						"Seleziona la Centrale Operativa:",
						"BlueGuard - Selezione Centrale",
						JOptionPane.QUESTION_MESSAGE,
						null,
						nomiCentrali,
						nomiCentrali[0]
				);

				if (scelta == null) {
					System.exit(0);
				}

				// Trova la centrale selezionata
				CentraleOperativa model = null;
				for (CentraleOperativa c : centrali) {
					if (c.getId().equals(scelta)) {
						model = c;
						break;
					}
				}

				// Crea View e Controller
				BlueGuardView view = new BlueGuardView(model.getId());
				new BlueGuardController(model, view);

				// Login specifico per la centrale scelta
				boolean autenticato = false;
				while (!autenticato) {
					String[] credenziali = view.mostraLogin(model.getId());
					if (credenziali == null) {
						System.exit(0);
					}
					if (model.login(credenziali[0], credenziali[1])) {
						autenticato = true;
						view.setVisible(true);
					} else {
						view.mostraErrore("Credenziali non valide. Riprova.");
					}
				}
			}
		});
	}
}