package com.lumiai.gui;

import javax.swing.Icon;
import java.awt.*;

/** A simple vertical three-dot "more options" icon, drawn with Graphics2D. */
public class ThreeDotsIcon implements Icon {

    private final int size;
    private final Color color;

    public ThreeDotsIcon(int size, Color color) {
        this.size = size;
        this.color = color;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(x, y);
        g2.setColor(color);

        double s = size;
        double d = s * 0.18;
        double cx = s * 0.5 - d / 2;

        g2.fillOval((int) cx, (int) (s * 0.08), (int) d, (int) d);
        g2.fillOval((int) cx, (int) (s * 0.41), (int) d, (int) d);
        g2.fillOval((int) cx, (int) (s * 0.74), (int) d, (int) d);

        g2.dispose();
    }

    @Override
    public int getIconWidth() {
        return size;
    }

    @Override
    public int getIconHeight() {
        return size;
    }
}
