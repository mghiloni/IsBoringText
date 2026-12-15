package it.cefi.view;

import java.awt.Color;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;

import java.util.stream.IntStream;

import javax.swing.BorderFactory;

import javax.swing.JPanel;

import it.cefi.model.Tabella;

public class PaintOption extends JPanel {

	private static final long serialVersionUID = 1L;

	private static final Color[] COLORS = { Color.WHITE, Color.BLACK, Color.DARK_GRAY, Color.GRAY, Color.LIGHT_GRAY,
			Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.MAGENTA, Color.PINK,
			new Color(0x8B4513), new Color(0x800080) };

	private Character[] chars = IntStream.rangeClosed(32, 126).mapToObj(cp -> (char) cp).toArray(Character[]::new);

	// private String[] colori = { "Cyan", "BLUE", "GREEN", "Orange", "Pink", "Red",
	// "White", "Yellow" };

	public PaintOption(Tabella tabella) {

		setLayout(new FlowLayout());
		setBorder(BorderFactory.createEtchedBorder());
		GridBagConstraints gridConstraints = new GridBagConstraints();
		gridConstraints.weightx = 1;
		gridConstraints.weighty = 1;
		gridConstraints.ipadx = 20;
		gridConstraints.ipady = 20;
		gridConstraints.fill = GridBagConstraints.HORIZONTAL;

		BoxSelection<Character> comboBox = new BoxSelection<>(chars, 5, 50, 8);
		comboBox.setFont(tabella.getFont());
		comboBox.addActionListener(_ -> {
			Character selezionata = (Character) comboBox.getSelectedItem();
			tabella.setSelectChar(selezionata);
		});

		ColorIcon[] palet = new ColorIcon[COLORS.length];

		for (int i = 0; i < COLORS.length; i++) {
			palet[i] = new ColorIcon(COLORS[i], 30, 30);
		}

		BoxSelection<ColorIcon> comboColor = new BoxSelection<>(palet, 5, 30, 4);
		comboColor.addActionListener(_ -> {
			Integer indexColor = (Integer) comboColor.getSelectedIndex();
			tabella.setColoreIndex(COLORS[indexColor]);

		});

//		String[] penelli = { "tondo", "1a1", "cosi" };
//		JComboBox<String> penBox = new JComboBox<>(penelli);
//		penBox.addActionListener(_ -> {
//			System.out.println("Slerfgfdgd");			
//			
//		});

//		String[] fonts = { "Chth", "BLhth", "GREhthEN", "Orhthange", "Phthink", "Rhthed" };
//		JComboBox<String> fontBox = new JComboBox<>(fonts);
//		fontBox.addActionListener(e -> {
//			//String font = (String) fontBox.getSelectedIndex();
//			Font f = tabella.getFontMio();
//			
//			
//			Map<TextAttribute, ? > jak = f.getAttributes();
//			jak.forEach((k, v) -> System.out.printf("%-15s : %s%n", k, v));
//			var g = jak.keySet();
//			
//		});

		add(comboBox);

		add(comboColor);

//		gridConstraints.gridy = 2;
//		add(penBox,gridConstraints);
//		
	}
}
