package it.cefi.model;

import java.awt.Color;
import java.awt.Component;

import java.awt.Dimension;
import java.awt.Font;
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

import javax.swing.BorderFactory;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class Tabella extends JTable {

	private static final long serialVersionUID = 1L;

	private final Color[][] colori;
	private final int dime;
	private char selectChar = '!';
	private Color coloreIndex = Color.WHITE;
	private String nomeFont = "Corbel";
	private boolean showNoShow;
	
	

//	private int[][] penQuadRTwo = { { 0, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1, -1 }, { 1, 1 }, { 1, -1 },
//			{ -1, 1 }, { 0, -2 }, { -2, 0 }, { 0, 2 }, { 2, 0 } };
//
//	private int[][] penQuad = { { 0, 0 }, { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 }, { -1, -1 }, { 1, 1 }, { 1, -1 },
//			{ -1, 1 } };
//
//	private int[][] standard = { { 0, 0 } };
//	private List<int[][]> pens = new ArrayList<>(Arrays.asList(standard, penQuad, penQuadRTwo));
//	private int penSelected = 0;

	public Tabella(int dime) {
		this.dime = dime;
	
	
		DefaultTableModel tableModel = new DefaultTableModel(dime, dime) {

			@Override
			public boolean isCellEditable(int row, int column) {
				// all cells false
				return false;
			}
		};

		super(tableModel);

		setRowHeight(11);
		for (int i = 0; i < dime; i++) {
			getColumnModel().getColumn(i).setMinWidth(11);

		}
//		MouseAdapter handler = new MouseAdapter() {
//			// https://www.fileformat.info/info/charset/UTF-16/list.htm?start=4096
//
//			@Override
//			public void mousePressed(MouseEvent e) {
//
//				int row = rowAtPoint(e.getPoint());
//				int col = columnAtPoint(e.getPoint());
//				if (row >= 0 && row <= dime - 1 && col >= 0 && col <= dime - 1)
//					drawHere(row, col, selectChar, coloreIndex);
//			}
//
//			@Override
//			public void mouseDragged(MouseEvent e) {
//				int row = rowAtPoint(e.getPoint());
//				int col = columnAtPoint(e.getPoint());
//				if (row >= 0 && row <= dime - 1 && col >= 0 && col <= dime - 1)
//					drawHere(row, col, selectChar, coloreIndex);
//			}
//		};
//
//		addMouseListener(handler);
		//addMouseMotionListener(handler); // <-- fondamentale per il drag

		colori = new Color[dime][dime];

		setFont(new Font("Corbel", Font.BOLD, 10));
		setIntercellSpacing(new Dimension(0, 0));

		//setShowGrid(false);
		setCellSelectionEnabled(false);

		DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;
			

			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				super.getTableCellRendererComponent(table, value, false, false, row, column);
				Color c = colori[row][column];
				setForeground(c != null ? c : Color.WHITE);
				setBackground(Color.BLACK);
				setBorder(showNoShow
			                ? BorderFactory.createLineBorder(Color.DARK_GRAY, 1)
			                : BorderFactory.createEmptyBorder());
				return this;
			}

			@Override
			public void setBorder(Border b) {
				super.setBorder(b);
			}
		};
		renderer.setHorizontalAlignment(SwingConstants.CENTER);
		renderer.setVerticalAlignment(SwingConstants.CENTER);
		
		setDefaultRenderer(Object.class, renderer);

	}

	// 3) il metodo che volevi: riga, colonna, colore
	public void setColore(int riga, int colonna, Color colore) {
		colori[riga][colonna] = colore;
		repaint(getCellRect(riga, colonna, false));
	}

	public void clean() {
		for (int i = 0; i < getRowCount(); i++) {
			for (int j = 0; j < getColumnCount(); j++) {
				final int r = i, c = j;

				setValueAt(' ', r, c);

			}

		}

	}

	
	
//	private final ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
//		Thread t = new Thread(r, "animazioni");
//		t.setDaemon(true);
//		return t;
//	});
//	private Future<?> corrente;
//
//	@FunctionalInterface
//	public interface Animazione {
//		void esegui() throws InterruptedException;
//	}
//
//	public void lancia(Animazione a) {
//		if (corrente != null && !corrente.isDone()) {
//			corrente.cancel(true);
//		}
//		corrente = executor.submit(() -> {
//			try {
//				a.esegui();
//			} catch (InterruptedException e) {
//				Thread.currentThread().interrupt();
//			}
//		});
//	}
//	public void fermaCorrente() {
//		if (corrente != null && !corrente.isDone()) {
//			corrente.cancel(true);
//		}
//	}
//
//	public void stop() {
//		executor.shutdownNow();
//	}

	
	public int getDime() {
		return dime;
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

	public String getNomeFont() {
		return nomeFont;
	}

	public void setNomeFont(String nomeFont) {
		this.nomeFont = nomeFont;
	}



	public boolean isShowNoShow() {
		return showNoShow;
	}

	public void gridNoGrid() {
	    showNoShow = !showNoShow;
	    setShowGrid(showNoShow);
	    repaint();
	}
	
	

}
