package com.lumiai.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * The pill-shaped sun/moon switch in the header that flips the whole
 * application between light and dark theme, matching the toggle in
 * the design reference.
 */
public class ToggleSwitch extends JComponent {

    private static final int W = 56;
    private static final int H = 28;

    public ToggleSwitch() {
        setPreferredSize(new Dimension(W, H));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Theme.toggle();
                repaint();
            }
        });
        Theme.addListener(this::repaint);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        boolean dark = Theme.isDark();

        g2.setPaint(new GradientPaint(0, 0, UIColors.PINK_LIGHT, W, 0, UIColors.PINK_MAIN));
        g2.fillRoundRect(0, 0, W, H, H, H);

        int thumbD = H - 6;
        int thumbX = dark ? W - thumbD - 3 : 3;
        g2.setColor(Color.WHITE);
        g2.fillOval(thumbX, 3, thumbD, thumbD);

        // Sun / moon glyph inside the thumb
        g2.setColor(dark ? new Color(0x4B, 0x3F, 0x72) : UIColors.GOLD_ACCENT);
        if (dark) {
            g2.fillOval(thumbX + 5, 8, thumbD - 10, thumbD - 10);
        } else {
            int cx = thumbX + thumbD / 2;
            int cy = H / 2;
            g2.fillOval(cx - 6, cy - 6, 12, 12);
            g2.setStroke(new BasicStroke(1.4f));
            for (int i = 0; i < 8; i++) {
                double angle = Math.toRadians(i * 45);
                int x1 = (int) (cx + Math.cos(angle) * 8);
                int y1 = (int) (cy + Math.sin(angle) * 8);
                int x2 = (int) (cx + Math.cos(angle) * 11);
                int y2 = (int) (cy + Math.sin(angle) * 11);
                g2.drawLine(x1, y1, x2, y2);
            }
        }

        g2.dispose();
    }
}
