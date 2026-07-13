package com.lumiai.gui;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.Path2D;

/** Simple vector paper-plane icon used on the send button. */
public class SendIcon implements Icon {

    private final int size;
    private final Color color;

    public SendIcon(int size, Color color) {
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
        Path2D plane = new Path2D.Double();
        plane.moveTo(s * 0.05, s * 0.50);
        plane.lineTo(s * 0.90, s * 0.10);
        plane.lineTo(s * 0.55, s * 0.50);
        plane.lineTo(s * 0.90, s * 0.10);
        plane.lineTo(s * 0.70, s * 0.92);
        plane.lineTo(s * 0.55, s * 0.50);
        plane.closePath();

        g2.fill(plane);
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
