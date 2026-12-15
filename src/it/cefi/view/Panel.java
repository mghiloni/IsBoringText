package it.cefi.view;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import java.awt.event.ActionListener;

import javax.swing.BorderFactory;

import javax.swing.JPanel;
import javax.swing.JSlider;


import it.cefi.model.Tabella;


public class Panel extends JPanel {

	private static final long serialVersionUID = 1L;

	private PressButton[] buttonsList = new PressButton[8];
	private String[] nomiFunzioni = { "chooseCharToFill", "animaUno", "iterS", "cubeInCube", "circolo", "fromCenter",
			"startTimer",  "tocToc" };
	private JSlider slider;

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
			case "chooseCharToFill" -> {
				Thread thread = new Thread(() -> {

					try {
						tabella.chooseCharToFill(20);

					} catch (InterruptedException p) {
						Thread.currentThread().interrupt();
					}

				});

				thread.start();

			}
			case "animaUno" -> {

				{
					Thread thread = new Thread(() -> {

						try {

							tabella.animaUno(20);

						} catch (InterruptedException p) {
							Thread.currentThread().interrupt();
						}

					});

					thread.start();

				}

			}

			case "iterS" -> {

				{
					Thread thread = new Thread(() -> {

						try {
							tabella.iterS(0, 0, 50, slider.getValue() * 10);

						} catch (InterruptedException p) {
							Thread.currentThread().interrupt();
						}

					});

					thread.start();

				}

			}
			case "cubeInCube" -> {

				{
					Thread thread = new Thread(() -> {

						try {
							tabella.cubeInCube(0, 0, 'µ', 60);

						} catch (InterruptedException p) {
							Thread.currentThread().interrupt();
						}

					});

					thread.start();

				}

			}
			case "circolo" -> {

				{
					Thread thread = new Thread(() -> {

						try {
							tabella.circolo('║');

						} catch (InterruptedException p) {
							Thread.currentThread().interrupt();
						}

					});

					thread.start();

				}

			}
			case "fromCenter" -> {

				{
					Thread thread = new Thread(() -> {

						try {
							tabella.fromCenter();

						} catch (InterruptedException p) {
							Thread.currentThread().interrupt();
						}

					});

					thread.start();

				}

			}
			case "startTimer" -> {

				{
					Thread thread = new Thread(() -> {

						try {

							tabella.startTimer(30, 0, 0);

						} catch (InterruptedException p) {
							Thread.currentThread().interrupt();
						}

					});

					thread.start();

				}
			}
			
			case "tocToc" -> {

				Thread thread = new Thread(() -> {

					try {
						tabella.tocToc();

					} catch (InterruptedException p) {
						Thread.currentThread().interrupt();
					}

				});

				thread.start();

			}
			
			

			}

		};

		slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 50); // orientamento, min, max, valore iniziale

		// Tacche e etichette (opzionale)
		slider.setMajorTickSpacing(10);
		slider.setMinorTickSpacing(10);
		slider.setPaintTicks(true);
		slider.setPaintLabels(true);
		slider.setSnapToTicks(true);

		// label ChoseColor
		// cmbo box color

		// label letter
		// txt char

		// label speed

		gridConstraints.gridwidth = 4;

		gridConstraints.gridx = 0;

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
