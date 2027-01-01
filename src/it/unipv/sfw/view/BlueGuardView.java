package it.unipv.sfw.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;

import it.unipv.sfw.model.EventoInquinante;
import it.unipv.sfw.model.MezzoIntervento;

public class BlueGuardView extends JFrame {

	private static final long serialVersionUID = 1L;

	// Palette colori tema marino / centrale operativa
	private static final Color BLU_HEADER = new Color(12, 45, 72);
	private static final Color BLU_PULSANTE = new Color(0, 120, 212);
	private static final Color VERDE_PULSANTE = new Color(34, 153, 84);
	private static final Color SFONDO_PANNELLO = new Color(242, 245, 249);
	private static final Color VERDE_LIBERO = new Color(20, 120, 60);
	private static final Color ARANCIONE_OCCUPATO = new Color(204, 85, 0);
	private static final Color ROSSO_ALLERTA = new Color(180, 30, 30);

	private DefaultListModel<String> mezziModel;
	private JList<String> listaMezziUI;

	private DefaultListModel<String> eventiModel;
	private JList<String> listaEventiUI;

	private DefaultListModel<String> storicoModel;
	private JList<String> listaStoricoUI;

	private JButton btnEseguiIntervento;
	private JButton btnRicaricaMezzo;

	public BlueGuardView(String idCentrale) {
		setTitle("BlueGuard - Centrale Operativa " + idCentrale);
		setSize(1100, 600);
		setMinimumSize(new Dimension(920, 520));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		getContentPane().setBackground(SFONDO_PANNELLO);

		// HEADER SUPERIORE
		JPanel headerPanel = new JPanel(new BorderLayout());
		headerPanel.setBackground(BLU_HEADER);
		headerPanel.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

		JLabel lblTitolo = new JLabel("BLUEGUARD  —  Centrale Operativa " + idCentrale);
		lblTitolo.setFont(new Font("SansSerif", Font.BOLD, 20));
		lblTitolo.setForeground(Color.WHITE);

		JLabel lblSottotitolo = new JLabel("Monitoraggio flotta, priorità emergenze e registro bonifiche");
		lblSottotitolo.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblSottotitolo.setForeground(new Color(180, 205, 225));

		JPanel titoliBox = new JPanel(new GridLayout(2, 1, 0, 3));
		titoliBox.setOpaque(false);
		titoliBox.add(lblTitolo);
		titoliBox.add(lblSottotitolo);

		headerPanel.add(titoliBox, BorderLayout.WEST);
		add(headerPanel, BorderLayout.NORTH);

		//PANNELLO CENTRALE CON LE 3 LISTE
		JPanel centerPanel = new JPanel(new GridLayout(1, 3, 14, 14));
		centerPanel.setBackground(SFONDO_PANNELLO);
		centerPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 10, 16));

		Font fontLista = new Font("SansSerif", Font.PLAIN, 13);

		// Lista Mezzi
		mezziModel = new DefaultListModel<>();
		listaMezziUI = new JList<>(mezziModel);
		listaMezziUI.setFont(fontLista);
		listaMezziUI.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		listaMezziUI.setCellRenderer(new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {
				JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
				String testo = value.toString();
				label.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));

				if (!isSelected) {
					if (testo.contains("Occupato")) {
						label.setForeground(ARANCIONE_OCCUPATO);
						label.setFont(label.getFont().deriveFont(Font.BOLD));
					} else if (testo.contains("⚠")) {
						label.setForeground(ROSSO_ALLERTA);
						label.setFont(label.getFont().deriveFont(Font.BOLD));
					} else {
						label.setForeground(VERDE_LIBERO);
					}
				}
				return label;
			}
		});
		JScrollPane scrollMezzi = creaScrollConTitolo(listaMezziUI, "Flotta e Stato Mezzi");

		// Lista Emergenze (Priorità)
		eventiModel = new DefaultListModel<>();
		listaEventiUI = new JList<>(eventiModel);
		listaEventiUI.setFont(fontLista);
		listaEventiUI.setCellRenderer(creaRendererConPadding());
		JScrollPane scrollEventi = creaScrollConTitolo(listaEventiUI, "Emergenze in Attesa");

		// Storico Interventi
		storicoModel = new DefaultListModel<>();
		listaStoricoUI = new JList<>(storicoModel);
		listaStoricoUI.setFont(fontLista);
		listaStoricoUI.setCellRenderer(creaRendererConPadding());
		JScrollPane scrollStorico = creaScrollConTitolo(listaStoricoUI, "Storico Interventi");

		centerPanel.add(scrollMezzi);
		centerPanel.add(scrollEventi);
		centerPanel.add(scrollStorico);
		add(centerPanel, BorderLayout.CENTER);

		// PANNELLO INFERIORE
		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 16));
		bottomPanel.setBackground(SFONDO_PANNELLO);
		bottomPanel.setBorder(BorderFactory.createEmptyBorder(4, 16, 16, 16));

		btnEseguiIntervento = creaPulsante("ESEGUI INTERVENTO", BLU_PULSANTE);
		btnRicaricaMezzo = creaPulsante("RICARICA MEZZO SELEZIONATO", VERDE_PULSANTE);

		bottomPanel.add(btnEseguiIntervento);
		bottomPanel.add(btnRicaricaMezzo);
		add(bottomPanel, BorderLayout.SOUTH);
	}

	// Metodi helper di stile

	private JScrollPane creaScrollConTitolo(JList<String> lista, String titolo) {
		JScrollPane scroll = new JScrollPane(lista);
		scroll.setBackground(Color.WHITE);
		TitledBorder bordo = BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(new Color(200, 210, 222), 1),
				" " + titolo + " "
		);
		bordo.setTitleFont(new Font("SansSerif", Font.BOLD, 13));
		bordo.setTitleColor(BLU_HEADER);
		scroll.setBorder(bordo);
		return scroll;
	}

	private JButton creaPulsante(String testo, Color coloreSfondo) {
		JButton btn = new JButton(testo);
		btn.setFont(new Font("SansSerif", Font.BOLD, 13));
		btn.setPreferredSize(new Dimension(250, 46));
		btn.setBackground(coloreSfondo);
		btn.setForeground(Color.WHITE);
		btn.setFocusPainted(false);
		btn.setOpaque(true);
		btn.setBorderPainted(false);
		return btn;
	}

	private DefaultListCellRenderer creaRendererConPadding() {
		return new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {
				JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
				label.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));
				return label;
			}
		};
	}

	// Metodi per aggiornare la grafica dal Controller

	public void aggiornaMezzi(List<MezzoIntervento> mezzi) {
		mezziModel.clear();
		for (MezzoIntervento m : mezzi) {
			String avviso = (m.getAutonomia() < m.getAutonomiaMax() * 0.2) ? " ⚠ Effettuare ricarica" : "";			String stato = m.isLibero() ? "Libero" : "Occupato";
			mezziModel.addElement(m.getId() + " | " + stato + " | Aut: " + String.format("%.2f", m.getAutonomia()) + avviso);
		}
	}

	public void aggiornaEventi(List<EventoInquinante> eventi) {
		eventiModel.clear();
		for (EventoInquinante e : eventi) {
			eventiModel.addElement(e.getId() + " | Priorità: " + String.format("%.2f", e.getPriorita()) + " | " + e.getInquinante());
		}
	}

	public void aggiornaStorico(List<String> storico) {
		storicoModel.clear();
		for (String s : storico) {
			storicoModel.addElement(s);
		}
	}

	// Getter per il Controller

	public JButton getBtnEseguiIntervento() {
		return btnEseguiIntervento;
	}

	public JButton getBtnRicaricaMezzo() {
		return btnRicaricaMezzo;
	}

	public int getIndiceMezzoSelezionato() {
		return listaMezziUI.getSelectedIndex();
	}

	// Metodi per i Pop-up e Login

	public void mostraErrore(String messaggio) {
		JOptionPane.showMessageDialog(this, messaggio, "Errore", JOptionPane.ERROR_MESSAGE);
	}

	public void mostraInfo(String messaggio) {
		JOptionPane.showMessageDialog(this, messaggio, "Info", JOptionPane.INFORMATION_MESSAGE);
	}

	public String[] mostraLogin(String idCentrale) {
		JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
		JTextField userField = new JTextField(15);
		JPasswordField passField = new JPasswordField(15);

		panel.add(new JLabel("Username:"));
		panel.add(userField);
		panel.add(new JLabel("Password:"));
		panel.add(passField);

		int scelta = JOptionPane.showConfirmDialog(
				this,
				panel,
				"BlueGuard - Login Centrale " + idCentrale,
				JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE
		);

		if (scelta == JOptionPane.OK_OPTION) {
			return new String[] {
					userField.getText().trim(),
					new String(passField.getPassword())
			};
		}
		return null;
	}
}