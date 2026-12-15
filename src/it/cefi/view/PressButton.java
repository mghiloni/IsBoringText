package it.cefi.view;



import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JButton;

import it.cefi.model.Tabella;

public class PressButton extends JButton {
	
	
	private static final long serialVersionUID = 1L;

	private Color bgColor;
	

	public PressButton(String name, Tabella tabella, Color col, int w, int h) {
		super(name);
		bgColor = col;
		setPreferredSize(new Dimension(w, h));
		setBackground(bgColor);
		
	}

	public Color getBgColor() {
		return bgColor;
	}

	public void setBgColor(Color bgColor) {
		this.bgColor = bgColor;
	}

	
	

	
//	private void executeAnimation() {
//		
//		Thread thread = new Thread(() -> {
//
//			try {
//
//				//tabella.chooseCharToFill('e',20,0);
//				//tabella.animaUno(20,1);
//				//tabella.animaQuad(20,3);
//				//tabella.iterS('h',3,3,4,2,30);
//				//tabella.cubeInCube(0,0,'a',90);
//				tabella.circolo('o', 2);
//				//tabella.fromCenter();
//			
//			} catch (InterruptedException p) {
//				Thread.currentThread().interrupt();
//			}
//
//		});
//
//		thread.start();
//		
//		
//	}
//


}
