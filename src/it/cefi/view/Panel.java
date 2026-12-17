package it.cefi.view;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import java.awt.event.ActionListener;

import javax.swing.BorderFactory;

import javax.swing.JPanel;



import it.cefi.model.Tabella;


public class Panel extends JPanel {

	private static final long serialVersionUID = 1L;

	private PressButton[] buttonsList = new PressButton[7];
	private String[] nomiFunzioni = { "chooseCharToFill", "animaUno", "cubeInCube", "circolo", "fromCenter",
			"startTimer",  "tocToc" };


	public Panel(Tabella tabella) {
		super();
		setLayout(new GridBagLayout());
		setBorder(BorderFactory.createEtchedBorder());
		GridBagConstraints gridConstraints = new GridBagConstraints();
		gridConstraints.weightx = 1;
		gridConstraints.weighty = 1;
		gridConstraints.ipadx = 20;
		gridConstraints.ipady = 20;

		gridConstraints.gridwidth = 6;

		gridConstraints.gridwidth = 1;
		ActionListener listener = e -> {
			switch (e.getActionCommand()) {
			   case "chooseCharToFill" -> tabella.lancia(() -> tabella.chooseCharToFill(5));
		        case "animaUno"         -> tabella.lancia(() -> tabella.animaUno(5));
		        case "cubeInCube"       -> tabella.lancia(() -> tabella.cubeInCube(0, 0, 30));
		        case "circolo"          -> tabella.lancia(tabella::circolo);
		        case "fromCenter"       -> tabella.lancia(tabella::fromCenter);
		        case "startTimer"       -> tabella.lancia(() -> tabella.startTimer(30, 0, 0));
		        case "tocToc"           -> tabella.lancia(tabella::tocToc);
		    }
		};




		// add(slider, gridConstraints);

		gridConstraints.gridwidth = 1;

		gridConstraints.gridx = 0;
		gridConstraints.gridy = 0;
		gridConstraints.fill = GridBagConstraints.BOTH;

		for (int i = 0; i < buttonsList.length; i++) {
			gridConstraints.gridy++;

			if ((i % 6) == 0) {
				gridConstraints.gridy = 1;
				gridConstraints.gridx++;
			}
			buttonsList[i] = new PressButton(nomiFunzioni[i].toString(), tabella, Color.YELLOW,80,40);
			buttonsList[i].setActionCommand(buttonsList[i].getName());
			buttonsList[i].addActionListener(listener);
			buttonsList[i].addActionListener(listener);
			add(buttonsList[i], gridConstraints);

		}

	}

}
