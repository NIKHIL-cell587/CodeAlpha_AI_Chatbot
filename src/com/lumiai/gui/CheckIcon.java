package com.lumiai.gui;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.Path2D;

/** Small double-checkmark icon (like a "delivered" indicator) drawn with vectors. */
public class CheckIcon implements Icon {

    private final int size;
    private final Color color;

    public CheckIcon(int size, Color color) {
        this.size = size;
        this.color = color;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(x, y);
        g2.setColor(color);
        g2.setStroke(new BasicStroke((float) (size * 0.14), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        double s = size;
        drawCheck(g2, 0, s);
        drawCheck(g2, s * 0.32, s);
        g2.dispose();
    }

    private void drawCheck(Graphics2D g2, double offsetX, double s) {
        Path2D path = new Path2D.Double();
        path.moveTo(offsetX + s * 0.02, s * 0.52);
        path.lineTo(offsetX + s * 0.26, s * 0.76);
        path.lineTo(offsetX + s * 0.68, s * 0.26);
        g2.draw(path);
    }

    @Override
    public int getIconWidth() {
        return size + (int) (size * 0.32);
    }

    @Override
    public int getIconHeight() {
        return size;
    }
}
