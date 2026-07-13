package com.lumiai.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * A pill-shaped button filled with the pink brand gradient, used for
 * the "+ New Chat" action and the circular send button.
 */
public class RoundedButton extends JButton {

    private final int radius;
    private float hoverAlpha = 0f;

    public RoundedButton(String text, int radius) {
        super(text);
        this.radius = radius;
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 14));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hoverAlpha = 0.12f;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hoverAlpha = 0f;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        g2.setPaint(new GradientPaint(0, 0, UIColors.PINK_MAIN, w, h, UIColors.PINK_DARK));
        g2.fillRoundRect(0, 0, w, h, radius, radius);

        if (hoverAlpha > 0f) {
            g2.setColor(new Color(1f, 1f, 1f, hoverAlpha));
            g2.fillRoundRect(0, 0, w, h, radius, radius);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}
