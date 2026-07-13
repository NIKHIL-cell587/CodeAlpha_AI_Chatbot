package com.lumiai.gui;

import javax.swing.Icon;
import java.awt.*;

/**
 * A small, hand-drawn red trash-bin icon used for the "delete this chat"
 * action. Drawn entirely with Graphics2D so it renders identically on
 * every system -- no reliance on emoji/Unicode glyphs being present in
 * the platform's fonts (which is what caused the empty "tofu box" seen
 * with text-based icons on some Windows setups).
 */
public class TrashIcon implements Icon {

    private final int size;
    private final Color color;

    public TrashIcon(int size, Color color) {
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

        // Lid
        g2.fillRoundRect((int) (s * 0.12), (int) (s * 0.18), (int) (s * 0.76), (int) (s * 0.10),
                (int) (s * 0.05), (int) (s * 0.05));
        // Handle
        g2.fillRoundRect((int) (s * 0.36), (int) (s * 0.04), (int) (s * 0.28), (int) (s * 0.10),
                (int) (s * 0.04), (int) (s * 0.04));

        // Bin body (slightly tapered)
        int[] xs = {(int) (s * 0.20), (int) (s * 0.80), (int) (s * 0.74), (int) (s * 0.26)};
        int[] ys = {(int) (s * 0.30), (int) (s * 0.30), (int) (s * 0.94), (int) (s * 0.94)};
        g2.fillPolygon(xs, ys, 4);

        // Vertical ribs (cut out, drawn in background-ish white for contrast)
        g2.setColor(new Color(255, 255, 255, 230));
        g2.setStroke(new BasicStroke((float) (s * 0.045), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine((int) (s * 0.38), (int) (s * 0.40), (int) (s * 0.40), (int) (s * 0.82));
        g2.drawLine((int) (s * 0.50), (int) (s * 0.40), (int) (s * 0.50), (int) (s * 0.82));
        g2.drawLine((int) (s * 0.62), (int) (s * 0.40), (int) (s * 0.60), (int) (s * 0.82));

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
