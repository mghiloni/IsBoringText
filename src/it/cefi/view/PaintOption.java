package it.cefi.view;

import java.awt.Color;


import java.util.stream.IntStream;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

import it.cefi.model.Pen;
import it.cefi.model.Tabella;

public class PaintOption extends JPanel {

	private static final long serialVersionUID = 1L;

	private static final Color[] COLORS = { Color.WHITE, Color.BLACK, Color.DARK_GRAY, Color.GRAY, Color.LIGHT_GRAY,
			Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.MAGENTA, Color.PINK,
			new Color(0x8B4513), new Color(0x800080) };

	private Character[] chars = IntStream.rangeClosed(33, 126).mapToObj(cp -> (char) cp).toArray(Character[]::new);
	
	
	private String[] pensName = {"standard", "penQuad", "penQuadRTwo"};
	
	// private String[] colori = { "Cyan", "BLUE", "GREEN", "Orange", "Pink", "Red",
	// "White", "Yellow" };

	public PaintOption(Tabella tabella, Pen pen) {

		setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
		setBorder(BorderFactory.createEtchedBorder());
		


		BoxSelection<Character> comboBox = new BoxSelection<>(chars, 5, 50, 8);
		comboBox.setFont(tabella.getFont());
		comboBox.addActionListener(_ -> {
			Character selezionata = (Character) comboBox.getSelectedItem();
			pen.setSelectChar(selezionata);
		});

		ColorIcon[] palet = new ColorIcon[COLORS.length];

		for (int i = 0; i < COLORS.length; i++) {
			palet[i] = new ColorIcon(COLORS[i], 50, 50);
		}

		BoxSelection<ColorIcon> comboColor = new BoxSelection<>(palet, 5, 50, 4);
		comboColor.addActionListener(_ -> {
			Integer indexColor = (Integer) comboColor.getSelectedIndex();
			pen.setColoreIndex(COLORS[indexColor]);
			

		});
		
		BoxSelection<String> comboPen= new BoxSelection<>(pensName, 5, 50, 4);
		comboPen.addActionListener(_ -> {
			Integer indexPen = (Integer) comboPen.getSelectedIndex();
			pen.setPenSelected(indexPen);
			
		});



		add(comboPen);
		
		add(comboBox);

		add(comboColor);

//		gridConstraints.gridy = 2;
//		add(penBox,gridConstraints);
//		
	}
}
