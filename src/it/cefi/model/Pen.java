package it.cefi.model;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import javax.swing.SwingUtilities;


public class Pen {
	
	private int[][] penQuadRTwo = { { 0, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1, -1 }, { 1, 1 }, { 1, -1 },
			{ -1, 1 }, { 0, -2 }, { -2, 0 }, { 0, 2 }, { 2, 0 } };

	private int[][] penQuad = { { 0, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1, -1 }, { 1, 1 }, { 1, -1 },
			{ -1, 1 } };

	private int[][] standard = { { 0, 0 } };
	
	private List<int[][]> pens = new ArrayList<>(Arrays.asList(standard, penQuad, penQuadRTwo));
	private int penSelected = 0;
	
	private Tabella tabella;
	
	private char selectChar = '!';
	private Color coloreIndex = Color.WHITE;
	
	private int dim;




	public Pen(Tabella tabella) {
		this.tabella = tabella;
		dim = tabella.getDime();
		MouseAdapter handler = new MouseAdapter() {
			// https://www.fileformat.info/info/charset/UTF-16/list.htm?start=4096

			@Override
			public void mousePressed(MouseEvent e) {

				int row = tabella.rowAtPoint(e.getPoint());
				int col = tabella.columnAtPoint(e.getPoint());
				if (row >= 0 && row <= dim - 1 && col >= 0 && col <= dim - 1)
					drawHere(row, col, selectChar, coloreIndex);
			}

			@Override
			public void mouseDragged(MouseEvent e) {
				int row = tabella.rowAtPoint(e.getPoint());
				int col = tabella.columnAtPoint(e.getPoint());
				if (row >= 0 && row <= dim - 1 && col >= 0 && col <= dim - 1)
					drawHere(row, col, selectChar, coloreIndex);
			}
		};

		tabella.addMouseListener(handler);
		tabella.addMouseMotionListener(handler);
	}
	

	private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
		Thread t = new Thread(r, "animazioni");
		t.setDaemon(true);
		return t;
	});
	private Future<?> corrente;

	@FunctionalInterface
	public interface Animazione {
		void esegui() throws InterruptedException;
	}

	public void lancia(Animazione a) {
		if (corrente != null && !corrente.isDone()) {
			corrente.cancel(true);
		}
		corrente = executor.submit(() -> {
			try {
				a.esegui();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		});
	}
	public void fermaCorrente() {
		if (corrente != null && !corrente.isDone()) {
			corrente.cancel(true);
		}
	}

	public void stop() {
		executor.shutdownNow();
	}
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

	/**
	 * Riempie il box del carattere scelto
	 * 
	 * @param sleep
	 * @param color
	 * @throws InterruptedException
	 */

	public void chooseCharToFill(long sleep) throws InterruptedException {

		char z = selectChar;
		final Color colore = coloreIndex;

		for (int i = 0; i < tabella.getRowCount(); i++) {
			for (int j = 0; j < tabella.getColumnCount(); j++) {
				final int r = i, c = j;
				writeOn(z,r,c, colore);
//				SwingUtilities.invokeLater(() -> {
//					tabella.setValueAt(z, r, c);
//					tabella.setColore(r, c, colore);
//				});
				Thread.sleep(sleep);

			}

		}
		
		
	}

	/*
	 * 
	 * int[][] penQuad = { { 0, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1,
	 * -1 }, { 1, 1 }, { 1, -1 },{ -1, 1 } };
	 * 
	 */

	public void penQuadPlus(final int riga, final int colonna, char z, Color indexColor, int[][] stampo) {
		final Color colore = indexColor;
		for (int i = 0; i < stampo.length; i++) {
			if (riga + stampo[i][0] < dim && colonna + stampo[i][1] < dim && riga + stampo[i][0] >= 0
					&& colonna + stampo[i][1] >= 0) {
				// z+=penQuad[i][0];
				
				tabella.setValueAt(z, riga + stampo[i][0], colonna + stampo[i][1]);
				tabella.setColore(riga + stampo[i][0], colonna + stampo[i][1], colore);
			}
		}

	}

	public void drawHere(final int riga, final int colonna, char z, Color indexColor) {

		if ((Character) tabella.getValueAt(riga, colonna) == null || (Character) tabella.getValueAt(riga, colonna) != z) {
			SwingUtilities.invokeLater(() -> {
				penQuadPlus(riga, colonna, z, indexColor, pens.get(penSelected));
				// setValueAt(z, riga, colonna);
				// setColore(riga, colonna, colore);

			});
		}

		SpyYou.seeYou(riga, colonna, z, indexColor);



	}

//	public void scriviDisegno(long sleep, String name) throws InterruptedException {
//		List<Glifo> grio = SpyYou.caricoScrittura(name);
//		
//		for (int i = 0; i < grio.size(); i++) {
//			if (grio.get(i) == null)
//				return;
//			final int r = grio.get(i).getPosRig(), c = grio.get(i).getPosCol();
//			char t = grio.get(i).getGlifu();
//			final Color colore = COLORI[grio.get(i).getColorGlifu()];
//			SwingUtilities.invokeLater(() -> {
//				
//				setValueAt(t, r, c);
//				setColore(r, c, colore);
//				
//			});
//			Thread.sleep(sleep);
//			
//		}
//		
//	}
	public void scriviDisegno(long sleep, String name) throws InterruptedException {
		List<Glifo> grio = SpyYou.caricoScrittura(name);

		for (int i = 0; i < grio.size(); i++) {
			if (grio.get(i) == null)
				return;
			final int r = grio.get(i).getPosRig(), c = grio.get(i).getPosCol();
			char t = grio.get(i).getGlifu();
			final Color colore = grio.get(i).getColorGlifu();
			SwingUtilities.invokeLater(() -> {
				
				penQuadPlus(r, c, t, colore, penQuad);

			});
			
			Thread.sleep(sleep);

		}
		

	}

	public void fotoADisegno(int[] wert, long sleep) throws InterruptedException {

		for (int y = 0, r = 0, c = 0; y < wert.length; y++, r++) {
			if ((y % dim) == 0) {
				r = 0;
				c++;
				c = c >= dim ? dim - 1 : c;

			}

			final int d = r, p = c, k = y;
			writeOn('*',p,d, new Color(wert[k]));
//			SwingUtilities.invokeLater(() -> {
//
//				tabella.setValueAt('¶', p, d);
//				tabella.setColore(p, d, new Color(wert[k]));
//
//			});

		}

	}

	public void fotoADisegnoGlifi(Glifo[] wert, long sleep) throws InterruptedException {

		for (int i = 0; i < wert.length; i++) {
			final int h = i;
			writeOn(wert[h].getGlifu(),wert[h].getPosRig(), wert[h].getPosCol(), wert[h].getColorGlifu());
//			SwingUtilities.invokeLater(() -> {
//
//				tabella.setValueAt(wert[h].getGlifu(), wert[h].getPosRig(), wert[h].getPosCol());
//				tabella.setColore(wert[h].getPosRig(), wert[h].getPosCol(), wert[h].getColorGlifu());
//
//			});
			// Thread.sleep(sleep);

		}

	}

	/*
	 * 
	 * lrimpie ma nl senso opposto
	 */
	public void animaUno(long sleep) throws InterruptedException {

		char t = selectChar;
		final Color colore = coloreIndex;

		for (int i = 0; i < tabella.getRowCount(); i++) {
			for (int j = tabella.getColumnCount() - 1; j >= 0; j--) {

				final int r = i, c = j;
				writeOn(t,r,c, colore);
//				SwingUtilities.invokeLater(() -> {
//
//					tabella.setValueAt(t, r, c);
//					tabella.setColore(r, c, colore);
//
//				});
				Thread.sleep(sleep);

			}

		}

	}

	/**
	 * DIsegna Quadrato, SOlo numeri dispari come quante!!!!
	 * 
	 * 
	 */
	private void iterS(int riga, int pivot, int quante, long sleep, char u, Color paint) throws InterruptedException {
		int dir = 1;
		int count = 0;
		int jp = dir == 1 ? riga : (tabella.getRowCount() - 1) - riga;
		quante = quante > dim ? dim : quante;

		final char z = u;
		final Color colore = paint;
		while (count < quante) {

			for (int h = 0, nr = jp; h < quante; h++, nr += dir) {
				final int d = nr, p = pivot;
				writeOn(z,p,d, colore);
//				SwingUtilities.invokeLater(() -> {
//					tabella.setValueAt(z, p, d);
//					tabella.setColore(p, d, colore);
//
//				});
				Thread.sleep(sleep);

			}
			pivot += dir;
			count++;
			riga += dir;

		}

	}

	/**
	 * 
	 * Disegna un quad dentro un quad
	 * 
	 * @param startx
	 * @param starty
	 * @param z
	 * @param quante
	 * @throws InterruptedException
	 */
	public void cubeInCube(int startx, int starty, int quante) throws InterruptedException {
		int count = 0;
		quante = quante > dim ? dim : quante;
		int cap = quante;
		int x = startx, y = starty;
		char z = selectChar;
		Color colore = coloreIndex;
		while (count <= cap) {

			iterS(x, y, quante, 5, z, colore);
			x++;
			y++;

			quante -= 2;
			cap--;
			count++;
			z++;

		}

	}

	private void iterColonne(int riga, int pivot, int quante, long sleep, char z, Color cooll)
			throws InterruptedException {
		int dir = pivot <= (tabella.getRowCount() / 2) ? 1 : -1;
		int jp = dir == 1 ? riga : (tabella.getRowCount() - 1) - riga;
		final Color colore = cooll;

		for (int h = 0, nr = jp; h < quante; h++, nr += dir) {
			final int d = nr, p = pivot;
			writeOn(z,p,d, colore);
//			SwingUtilities.invokeLater(() -> {
//				tabella.setValueAt(z, p, d);
//				tabella.setColore(p, d, colore);
//
//			});
			Thread.sleep(sleep);

		}

	}

	private void iterNum(int riga, int pivot, String[] num, int i) throws InterruptedException {
		int dir = pivot <= (tabella.getRowCount() / 2) ? 1 : -1;
		int jp = dir == 1 ? riga : (tabella.getRowCount() - 1) - riga;
		int quante = 5;
		for (int h = 0, nr = jp; h < quante; h++, nr += dir) {
			final Color colore = coloreIndex;
			final int d = nr, p = pivot, l = h;
			writeOn((num[i].charAt(l)),p,d, colore);

//			SwingUtilities.invokeLater(() -> {
//				tabella.setValueAt(num[i].charAt(l), p, d);
//				tabella.setColore(p, d, colore);
//
//			});

		}

	}

	private void iterRighe(int colonna, int pivot, int quante, long sleep, char z, Color cooll)
			throws InterruptedException {
		int dir = pivot <= (tabella.getColumnCount() / 2) ? -1 : 1;
		int jp = dir == 1 ? colonna : (tabella.getColumnCount() - 1) - colonna;
		final Color colore = cooll;

		for (int h = 0, nr = jp; h < quante; h++, nr += dir) {
			final int d = pivot, p = nr;
			writeOn(z,p,d, colore);

//			SwingUtilities.invokeLater(() -> {
//				tabella.setValueAt(z, p, d);
//				tabella.setColore(p, d, colore);
//
//			});
			Thread.sleep(sleep);

		}

	}

	/**
	 * snake
	 * 
	 * @param z
	 * @param color
	 * @throws InterruptedException
	 */
	public void circolo() throws InterruptedException {
		int quante = tabella.getColumnCount();
		int s = 0, pv = 0, pn = tabella.getColumnCount() - 1;
		final Color colore = coloreIndex;
		char z = selectChar;
		while (quante != 1) {
//			Add limit to th snake

			// if(s > 20 && pv>20) {
//				return;
//			}
			iterColonne(s, pv, quante, 10, z, colore); // sopra
			iterRighe(s, pn, quante, 10, z, colore); // destra
			quante--;
			iterColonne(s, pn, quante, 10, z, colore); // sotto
			iterRighe(s, pv, quante, 10, z, colore); // sinistra
			quante--;
			s++;
			pv++;
			pn--;

			// quante -= 2;

		}

	}

	/**
	 * 
	 * teorema del caos
	 * 
	 * @throws InterruptedException
	 */
	public void fromCenter() throws InterruptedException {
		int cos = dim / 2;
		int coox;
		int cooy;
		final Color colore = coloreIndex;

		int[][] dire = { { 0, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1, -1 }, { 1, 1 }, { 1, -1 }, { -1, 1 }

		};

		int count = 0;
		while (count < cos) {
			int i = count != 0 ? 1 : 0;
			for (; i < dire.length; i++) {

				coox = dire[i][0] + cos;
				cooy = dire[i][1] + cos;

				final int d = coox, p = cooy, z = selectChar + count;

				// System.out.println(d + " " + p);
				if (d < tabella.getColumnCount() && p < tabella.getColumnCount()) {
					writeOn((char)z,d,p, colore);
//					SwingUtilities.invokeLater(() -> {
//						tabella.setValueAt((char) z, d, p);
//						tabella.setColore(d, p, colore);
//
//					});
					Thread.sleep(100);
				}

			}
			count++;


			for (int c = 1; c < dire.length; c++) {

				if (dire[c][0] != 0) {

					dire[c][0] = dire[c][0] > 0 ? ++dire[c][0] : --dire[c][0];
				}
				if (dire[c][1] != 0) {

					dire[c][1] = dire[c][1] > 0 ? ++dire[c][1] : --dire[c][1];
				}

			}


		}
	}

	private final Map<Integer, String[]> digits = new HashMap<>(
			Map.of(0, new String[] { "#####", "#   #", "#   #", "#   #", "#####" }, 1,
					new String[] { "  #  ", " ##  ", "  #  ", "  #  ", "#####" }, 2,
					new String[] { "#####", "    #", "#####", "#    ", "#####" }, 3,
					new String[] { "#####", "    #", "#####", "    #", "#####" }, 4,
					new String[] { "#   #", "#   #", "#####", "    #", "    #" }, 5,
					new String[] { "#####", "#    ", "#####", "    #", "#####" }, 6,
					new String[] { "#####", "#    ", "#####", "#   #", "#####" }, 7,
					new String[] { "#####", "    #", "   # ", "  #  ", "  #  " }, 8,
					new String[] { "#####", "#   #", "#####", "#   #", "#####" }, 9,
					new String[] { "#####", "#   #", "#####", "    #", "#####" }

			));

	public void startTimer(int s, int x, int y) throws InterruptedException {

		int start = x;
		int fine = y;

		int tens = (s / 10) % 10;
		int units = 0;

		if (tens > 0) {
			units = s % 10;
		} else {
			units = s;
		}

		for (int g = tens, u = units, asd = s; asd >= 0; asd--, u--) {
			if (u < 0) {
				u = 9;
				g--;
			}
			String[] num = digits.get(g);
			String[] mun = digits.get(u);
			int p = 0;
			while (p < 5) {
				iterNum(start, fine, num, p);
				iterNum(start + 6, fine, mun, p);
				fine++;
				p++;
				// start = meta;
			}
			Thread.sleep(1000);

			fine = y;
		}

	}

	public void pressedCount(int s) throws InterruptedException {
		int colonna = (dim / 2) - 2;
		int riga = (dim / 2) - 2;

		for (int i = 0; i < 5; i++) {
			iterNum(riga, colonna, digits.get(s), i);
			colonna++;
		}

	}

	/**
	 * Cerca rstituisc la posiozione
	 * 
	 * @return
	 * @throws InterruptedException
	 */
	public Integer[] tocToc() throws InterruptedException {
		boolean trovato = false;
		Integer[] result = new Integer[2];
		int c = 0;
		int r = 0;
		while (!trovato) {
			System.out.println("r ->" + r + " c->" + c);
			Thread.sleep(500);
			if (tabella.getValueAt(r, c) != null) {
				result[0] = r;
				result[1] = c;

				System.out.println("Trovato");
				trovato = true;
			}
			r += 5;
			if (r >= tabella.getColumnCount()) {
				c += 5;
				r = 0;
			}
			if (r > dim || c > dim) {
				System.out.println("nall");
				return result;
			}

		}

		return result;

	}
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	
	private void writeOn(char z, int d, int p, Color colore) {
		SwingUtilities.invokeLater(() -> {
			tabella.setValueAt(z, d, p);
			tabella.setColore(d, p, colore);

		});
		
	}
	
	public Tabella getTabella() {
		return tabella;
	}
	public List<int[][]> getPens() {
		return pens;
	}

	public int getPenSelected() {
		return penSelected;
	}

	public void setPenSelected(int penSelected) {
		this.penSelected = penSelected;
	}
	public char getSelectChar() {
		return selectChar;
	}
	public void setSelectChar(char selectChar) {
		this.selectChar = selectChar;
	}
	public Color getColoreIndex() {
		return coloreIndex;
	}
	public void setColoreIndex(Color coloreIndex) {
		this.coloreIndex = coloreIndex;
	}
	
	
	
}
