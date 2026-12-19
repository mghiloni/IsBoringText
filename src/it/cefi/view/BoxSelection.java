package it.cefi.view;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.Rectangle;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.DefaultListCellRenderer;
import javax.swing.SwingConstants;

import javax.swing.ScrollPaneConstants;

import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

public class BoxSelection<E> extends JComboBox<E> {

	private static final long serialVersionUID = 1L;

	private final int columns;
	private final int cellWidth;
	private final int maxRows;
	private int charSize = 20;

	public BoxSelection(E[] items, int columns, int cellWidth, int maxRows) {
		super(items);

		this.columns = columns;
		this.cellWidth = cellWidth;
		this.maxRows = maxRows;

		Font font = new Font("Corbel", Font.BOLD, charSize);

		setUI(new BasicComboBoxUI() {

			@Override
			public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
			    Object value = comboBox.getSelectedItem();
			    if (value == null) return;

			    ListCellRenderer<Object> r = comboBox.getRenderer();
			    Component c = r.getListCellRendererComponent(listBox, value, -1, false, false);
			    c.setFont(font);   // forzato qui, dopo che il renderer ha finito

			    currentValuePane.paintComponent(g, c, comboBox,
			            bounds.x, bounds.y, bounds.width, bounds.height);
			}
			
			@Override
			protected void installDefaults() {
				super.installDefaults();
				squareButton = false;
				comboBox.setFont(font);
			}

			@Override
			protected JButton createArrowButton() {
				JButton b = super.createArrowButton();
				b.setPreferredSize(new Dimension(10, 10));
				return b;
			}

			@Override
			protected ComboPopup createPopup() {
				return new BasicComboPopup(comboBox) {
					private static final long serialVersionUID = 1L;

					{
						list.setLayoutOrientation(JList.HORIZONTAL_WRAP);
						list.setVisibleRowCount(-1);
						list.setFixedCellWidth(BoxSelection.this.cellWidth);
						scroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
					}

					@Override
					protected Rectangle computePopupBounds(int px, int py, int pw, int ph) {
						int cols = BoxSelection.this.columns;
						int cw = BoxSelection.this.cellWidth;
						int n = comboBox.getItemCount();
						int totalRows = Math.max(1, (int) Math.ceil(n / (double) cols));
						int rows = Math.min(BoxSelection.this.maxRows, totalRows);

					
						Object proto = comboBox.getItemAt(0);
						Component c = comboBox.getRenderer().getListCellRendererComponent(list, proto, 0, false, false);
						int ch = c.getPreferredSize().height;
						list.setFixedCellWidth(cw);
						list.setFixedCellHeight(ch);

					
						Insets in = scroller.getInsets();
						int w = cols * cw + in.left + in.right;
						int h = rows * ch + in.top + in.bottom;

						
						if (totalRows > rows) {
							w += scroller.getVerticalScrollBar().getPreferredSize().width;
						}
						return super.computePopupBounds(px, py, w, h);
					}
				};
			}
		});
		setFont(font);

		setRenderer(new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
					boolean cellHasFocus) {
				JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected,
						cellHasFocus);
				label.setFont(font);
				label.setHorizontalAlignment(SwingConstants.CENTER); // opzionale
				return label;
			}
		});

	}

	public int getCharSize() {
		return charSize;
	}

	public void setCharSize(int charSize) {
		this.charSize = charSize;
	}
	
	
	

}