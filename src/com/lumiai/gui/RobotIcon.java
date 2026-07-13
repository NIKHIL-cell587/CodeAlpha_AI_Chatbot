package com.lumiai.gui;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * A small, self-contained vector icon of a cute robot face, drawn with
 * Graphics2D so the project has zero external image dependencies.
 * Used as the bot avatar throughout the interface.
 */
public class RobotIcon implements Icon {

    private final int size;
    private final Color headColor;
    private final Color faceColor;
    private final Color accentColor;

    public RobotIcon(int size, Color headColor, Color faceColor, Color accentColor) {
        this.size = size;
        this.headColor = headColor;
        this.faceColor = faceColor;
        this.accentColor = accentColor;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(x, y);

        double s = size;

        // Antenna
        g2.setColor(accentColor);
        g2.setStroke(new BasicStroke((float) (s * 0.05)));
        g2.drawLine((int) (s * 0.5), (int) (s * 0.04), (int) (s * 0.5), (int) (s * 0.16));
        g2.fillOval((int) (s * 0.42), (int) (s * -0.02), (int) (s * 0.16), (int) (s * 0.16));

        // Head
        g2.setColor(headColor);
        RoundRectangle2D head = new RoundRectangle2D.Double(s * 0.08, s * 0.16, s * 0.84, s * 0.76, s * 0.30, s * 0.30);
        g2.fill(head);

        // Face plate
        g2.setColor(faceColor);
        RoundRectangle2D face = new RoundRectangle2D.Double(s * 0.18, s * 0.30, s * 0.64, s * 0.46, s * 0.20, s * 0.20);
        g2.fill(face);

        // Eyes
        g2.setColor(accentColor);
        double eyeW = s * 0.10;
        double eyeH = s * 0.14;
        g2.fillRoundRect((int) (s * 0.32), (int) (s * 0.42), (int) eyeW, (int) eyeH, (int) eyeW, (int) eyeH);
        g2.fillRoundRect((int) (s * 0.58), (int) (s * 0.42), (int) eyeW, (int) eyeH, (int) eyeW, (int) eyeH);

        // Smile
        g2.setStroke(new BasicStroke((float) (s * 0.045), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawArc((int) (s * 0.36), (int) (s * 0.52), (int) (s * 0.28), (int) (s * 0.16), 200, 140);

        // Side ears
        g2.setColor(headColor);
        g2.fillRoundRect((int) (s * 0.0), (int) (s * 0.40), (int) (s * 0.10), (int) (s * 0.22), (int) (s * 0.08), (int) (s * 0.08));
        g2.fillRoundRect((int) (s * 0.90), (int) (s * 0.40), (int) (s * 0.10), (int) (s * 0.22), (int) (s * 0.08), (int) (s * 0.08));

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
