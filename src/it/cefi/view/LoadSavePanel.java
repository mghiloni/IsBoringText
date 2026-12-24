package it.cefi.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import it.cefi.model.Pen;
import it.cefi.model.SpyYou;
import it.cefi.model.Tabella;

public class LoadSavePanel extends JPanel {

	private static final long serialVersionUID = 1L;

	private PressButton[] buttonsList = new PressButton[4];
	private String[] nomiFunzioni = { "Save", "scriviDisegno", "Clean", "Grid" };

	public LoadSavePanel(Tabella tabella, Pen pen) {
		super();
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		ActionListener listener = e -> {
			switch (e.getActionCommand()) {

			case "scriviDisegno" -> pen.lancia(() -> pen.scriviDisegno(10, "dati.bin"));

			case "Clean" -> pen.lancia(() -> tabella.clean());
			case "Save" -> pen.lancia(() -> SpyYou.salvaScrittura());
			case "Grid" -> tabella.gridNoGrid();
			
			}

		};

		for (int i = 0; i < buttonsList.length; i++) {
			buttonsList[i] = new PressButton(nomiFunzioni[i].toString(), tabella, Color.GREEN, 140, 100);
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
