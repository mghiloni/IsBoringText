package it.cefi.view;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JToolBar;

public class MyToolBar extends JToolBar{


	private static final long serialVersionUID = 1L;
	

	public MyToolBar(JPanel f) {
		super();
		setLayout(new BorderLayout());
	
		add(f);
		
		
	}
	
	
	

}
