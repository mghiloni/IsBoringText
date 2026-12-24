package it.cefi.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

import it.cefi.model.Pen;
import it.cefi.model.Tabella;


public class PanelAnimation extends JPanel {

	private static final long serialVersionUID = 1L;

	private PressButton[] buttonsList = new PressButton[7];
	private String[] nomiFunzioni = { "chooseCharToFill", "animaUno", "cubeInCube", "circolo", "fromCenter",
			"startTimer",  "tocToc" };


	public PanelAnimation(Tabella tabella, Pen pen) {
		super();
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		setBorder(BorderFactory.createEtchedBorder());
		
		ActionListener listener = e -> {
			switch (e.getActionCommand()) {
			   case "chooseCharToFill" -> pen.lancia(() -> pen.chooseCharToFill(5));
		        case "animaUno"         -> pen.lancia(() -> pen.animaUno(5));
		        case "cubeInCube"       -> pen.lancia(() -> pen.cubeInCube(0, 0, 30));
		        case "circolo"          -> pen.lancia(pen::circolo);
		        case "fromCenter"       -> pen.lancia(pen::fromCenter);
		        case "startTimer"       -> pen.lancia(() -> pen.startTimer(30, 0, 0));
		        case "tocToc"           -> pen.lancia(pen::tocToc);
		        case "stopAnimation" -> pen.fermaCorrente();

		    }
		};




	

		for (int i = 0; i < buttonsList.length; i++) {
			
			buttonsList[i] = new PressButton(nomiFunzioni[i].toString(), tabella, Color.YELLOW,80,40);
			buttonsList[i].setActionCommand(buttonsList[i].getName());
			buttonsList[i].addActionListener(listener);
			buttonsList[i].setMaximumSize(new Dimension(Integer.MAX_VALUE, buttonsList[i].getPreferredSize().height));
			buttonsList[i].setAlignmentX(Component.CENTER_ALIGNMENT);
			add(buttonsList[i]);

		}
		
		PressButton stopExec = new PressButton("stopAnimation", tabella, Color.RED,100,80); 

		stopExec.setActionCommand("stopAnimation");
		stopExec.addActionListener(listener);
		stopExec.setAlignmentX(Component.CENTER_ALIGNMENT);
		add(stopExec);
	}

}
