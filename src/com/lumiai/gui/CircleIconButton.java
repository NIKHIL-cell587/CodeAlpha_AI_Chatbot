package com.lumiai.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** A perfectly circular button filled with the pink gradient, holding a centered icon. */
public class CircleIconButton extends JButton {

    private float hoverAlpha = 0f;

    public CircleIconButton(Icon icon, int diameter) {
        super(icon);
        setPreferredSize(new Dimension(diameter, diameter));
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hoverAlpha = 0.15f;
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
        g2.fillOval(0, 0, w, h);

        if (hoverAlpha > 0f) {
            g2.setColor(new Color(1f, 1f, 1f, hoverAlpha));
            g2.fillOval(0, 0, w, h);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}
