package it.cefi.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import it.cefi.model.SpyYou;
import it.cefi.model.Tabella;

public class LoadSavePanel extends JPanel {

	private static final long serialVersionUID = 1L;

	private PressButton[] buttonsList = new PressButton[3];
	private String[] nomiFunzioni = { "Save", "scriviDisegno", "Clean" };

	public LoadSavePanel(Tabella tabella) {
		super();
		setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));

		ActionListener listener = e -> {
			switch (e.getActionCommand()) {

			case "scriviDisegno" -> {

				Thread thread = new Thread(() -> {

					try {
						tabella.scriviDisegno(10, "dati.bin");

					} catch (InterruptedException p) {
						Thread.currentThread().interrupt();
					}

				});

				thread.start();

			}
			case "Clean" -> {
				tabella.clean();
			}
			case "Save" -> {
				SpyYou.salvaScrittura();
			}

			}

		};
		
		for (int i = 0; i < buttonsList.length; i++) {
			buttonsList[i] = new PressButton(nomiFunzioni[i].toString(), tabella, Color.GREEN,190,150);
			buttonsList[i].setActionCommand(buttonsList[i].getName());
			buttonsList[i].addActionListener(listener);
			buttonsList[i].setMaximumSize(new Dimension(Integer.MAX_VALUE, buttonsList[i].getPreferredSize().height));
			buttonsList[i].setAlignmentX(Component.CENTER_ALIGNMENT);
			add(buttonsList[i]);

		}
		
//		BoxSelection<PressButton> comboSaveLoad = new BoxSelection<>(buttonsList,6,45,8);
//		comboSaveLoad.addActionListener(_ -> {
//			System.out.println("Premuto");
//			PressButton press = (PressButton) comboSaveLoad.getItemAt(comboSaveLoad.getSelectedIndex());
//			
//			
//		    
//		});
//		
		
		
		
		
		

	}

}
