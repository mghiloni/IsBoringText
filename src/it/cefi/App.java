package it.cefi;



import javax.swing.SwingUtilities;

import it.cefi.model.Tabella;
import it.cefi.view.MainFrame;







public class App {




	void main() {
		
		
		
	
		



		SwingUtilities.invokeLater(() ->  new MainFrame(new Tabella(70)));
		
		
		
		




	}

}
