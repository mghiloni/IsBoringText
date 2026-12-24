package it.cefi.view;



import java.awt.BorderLayout;

import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JToolBar;

import it.cefi.model.Pen;
import it.cefi.model.Tabella;








public class MainFrame extends JFrame{

	private static final long serialVersionUID = 1L;


	

	private PanelAnimation extraPanel;
	private PaintOption paneBox;
	private LoadSavePanel loadSavePanel;
	private Pen pen;
	

	public MainFrame(Tabella tabella) {
		super("IsBoringText");
		setSize(1250, 920);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		Image icon = new ImageIcon(getClass().getResource("/icon.png")).getImage();
	    setIconImage(icon);
	    pen = new Pen(tabella);
		//panel = new Panel(tabella);
		loadSavePanel = new LoadSavePanel(tabella, pen);
		paneBox = new PaintOption(tabella,pen);
		
		JToolBar toolBar = new JToolBar(JToolBar.VERTICAL);
		toolBar.add(paneBox);
		toolBar.add(Box.createVerticalGlue());
		toolBar.add(loadSavePanel);
		//MyToolBar toolBar2 = new MyToolBar(loadSavePanel);
		extraPanel = new PanelAnimation(tabella, pen);
		add(toolBar, BorderLayout.WEST);
		//add(toolBar2, BorderLayout.NORTH);
   
		JToolBar toolBar3 = new JToolBar(JToolBar.VERTICAL);
		toolBar3.add(extraPanel);
		add(toolBar3, BorderLayout.EAST);
     
		//add(paneBox);
		//add(panel);

		


		setFocusable(true);
		
		//tabella.setPreferredScrollableViewportSize(new Dimension(100, 100)); // quadrata
		

		JPanel wrapper = new JPanel(new GridBagLayout()); // centra il contenuto
		wrapper.add(tabella);
		//add(tabella, BorderLayout.CENTER);
		add(wrapper, BorderLayout.CENTER);
		
		//tabella.setFocusable(true);
		
		setResizable(true);
		//pack();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);

	}



	
	
	
}
