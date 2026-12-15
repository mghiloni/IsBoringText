package it.cefi.view;

import java.awt.Component;

import java.awt.Insets;
import java.awt.Rectangle;

import javax.swing.JComboBox;
import javax.swing.JList;

import javax.swing.ScrollPaneConstants;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

public class BoxSelection<E> extends JComboBox<E> {

    private static final long serialVersionUID = 1L;

    private final int columns;
    private final int cellWidth;
    private final int maxRows;

    public BoxSelection(E[] items, int columns, int cellWidth, int maxRows) {
        super(items);
        this.columns = columns;
        this.cellWidth = cellWidth;
        this.maxRows = maxRows;
        
        setUI(new BasicComboBoxUI() {

			@Override
            protected ComboPopup createPopup() {
                return new BasicComboPopup(comboBox) {
                    private static final long serialVersionUID = 1L;

                    {
                        list.setLayoutOrientation(JList.HORIZONTAL_WRAP);
                        list.setVisibleRowCount(-1);
                        list.setFixedCellWidth(BoxSelection.this.cellWidth);
                        scroller.setHorizontalScrollBarPolicy(
                                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
                    }

                    @Override
                    protected Rectangle computePopupBounds(int px, int py, int pw, int ph) {
                        int cols = BoxSelection.this.columns;
                        int cw = BoxSelection.this.cellWidth;
                        int n = comboBox.getItemCount();
                        int totalRows = Math.max(1, (int) Math.ceil(n / (double) cols));
                        int rows = Math.min(BoxSelection.this.maxRows, totalRows);

                        // altezza cella reale: la prendo dal renderer, non a occhio
                        Object proto = comboBox.getItemAt(0);
                        Component c = comboBox.getRenderer().getListCellRendererComponent(
                                list, proto, 0, false, false);
                        int ch = c.getPreferredSize().height;
                        list.setFixedCellWidth(cw);
                        list.setFixedCellHeight(ch);

                        // margini reali del bordo dello scroller
                        Insets in = scroller.getInsets();
                        int w = cols * cw + in.left + in.right;
                        int h = rows * ch + in.top + in.bottom;

                        // se serve la scrollbar verticale, aggiungo la sua larghezza
                        if (totalRows > rows) {
                            w += scroller.getVerticalScrollBar().getPreferredSize().width;
                        }
                        return super.computePopupBounds(px, py, w, h);
                    }
                };
            }
        });
    }


}