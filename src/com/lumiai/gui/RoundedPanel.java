package com.lumiai.gui;

import javax.swing.*;
import java.awt.*;

/**
 * A JPanel that paints itself as a rounded rectangle, optionally filled
 * with a vertical gradient instead of a flat color. Used everywhere we
 * need a "card" look (chat bubbles, buttons, header bars, input field).
 */
public class RoundedPanel extends JPanel {

    private int radius;
    private Color fillColor;
    private Color gradientTo;
    private Color borderColor;

    public RoundedPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
    }

    public void setFillColor(Color c) {
        this.fillColor = c;
        this.gradientTo = null;
        repaint();
    }

    public void setGradient(Color from, Color to) {
        this.fillColor = from;
        this.gradientTo = to;
        repaint();
    }

    public void setBorderColor(Color c) {
        this.borderColor = c;
        repaint();
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        if (gradientTo != null) {
            g2.setPaint(new GradientPaint(0, 0, fillColor, w, h, gradientTo));
        } else if (fillColor != null) {
            g2.setPaint(fillColor);
        }

        if (fillColor != null) {
            g2.fillRoundRect(0, 0, w, h, radius, radius);
        }

        if (borderColor != null) {
            g2.setPaint(borderColor);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(0, 0, w - 1, h - 1, radius, radius);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}
