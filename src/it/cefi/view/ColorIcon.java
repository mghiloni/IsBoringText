package it.cefi.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;

import javax.swing.Icon;

public class ColorIcon implements Icon {

    public enum Forma { QUADRATO, CERCHIO, ARROTONDATO, TRIANGOLO, ROMBO }

    private final Color color;
    private final int w, h;
    private final Forma forma;

    // vecchio costruttore: il codice che hai già continua a funzionare
    public ColorIcon(Color color, int w, int h) {
        this(color, w, h, Forma.QUADRATO);
    }

    public ColorIcon(Color color, int w, int h, Forma forma) {
        this.color = color;
        this.w = w;
        this.h = h;
        this.forma = forma;
    }

    @Override public int getIconWidth()  { return w; }
    @Override public int getIconHeight() { return h; }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
        Shape s = creaForma(x, y);
        g2.setColor(color);
        g2.fill(s);
        g2.setColor(Color.GRAY);
        g2.draw(s);
        g2.dispose();
    }

    private Shape creaForma(int x, int y) {
        int lw = w - 1;
        int lh = h - 1;
        switch (forma) {
            case CERCHIO:
                return new Ellipse2D.Double(x, y, lw, lh);
            case ARROTONDATO:
                return new RoundRectangle2D.Double(x, y, lw, lh, 6, 6);
            case TRIANGOLO:
                return new Polygon(new int[] { x + lw / 2, x + lw, x },
                                   new int[] { y, y + lh, y + lh }, 3);
            case ROMBO:
                return new Polygon(
                        new int[] { x + lw / 2, x + lw,     x + lw / 2, x },
                        new int[] { y,          y + lh / 2, y + lh,     y + lh / 2 },
                        4);
            default:
                return new Rectangle(x, y, lw, lh);
        }
    }

    public Color getColor() {
        return color;
    }

    public Forma getForma() {
        return forma;
    }
}