package it.cefi.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;

import javax.swing.Icon;

public class ColorIcon implements Icon {
    private final Color color;
    private final int w, h;
    

    public ColorIcon(Color color, int w, int h) {
        this.color = color;
        this.w = w;
        this.h = h;
    }

    @Override public int getIconWidth()  { return w; }
    @Override public int getIconHeight() { return h; }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        g.setColor(color);
        g.fillRect(x, y, w, h);
        g.setColor(Color.GRAY);
        g.drawRect(x, y, w - 1, h - 1);
    }

	public Color getColor() {
		return color;
	}
    
    
}
