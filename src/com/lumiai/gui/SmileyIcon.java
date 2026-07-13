package com.lumiai.gui;

import javax.swing.Icon;
import java.awt.*;

/** A simple vector smiley face used as the decorative emoji-picker icon in the composer. */
public class SmileyIcon implements Icon {

    private final int size;
    private final Color color;

    public SmileyIcon(int size, Color color) {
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
        g2.setStroke(new BasicStroke((float) (s * 0.08)));
        g2.drawOval((int) (s * 0.06), (int) (s * 0.06), (int) (s * 0.88), (int) (s * 0.88));

        g2.fillOval((int) (s * 0.32), (int) (s * 0.36), (int) (s * 0.10), (int) (s * 0.10));
        g2.fillOval((int) (s * 0.58), (int) (s * 0.36), (int) (s * 0.10), (int) (s * 0.10));

        g2.drawArc((int) (s * 0.28), (int) (s * 0.46), (int) (s * 0.44), (int) (s * 0.28), 200, 140);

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
