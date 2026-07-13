package com.lumiai.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

/**
 * One row in the sidebar's "Chat History" list: a colored dot, a title,
 * a timestamp, and a small delete (trash) button that appears so any
 * saved conversation can be removed, the same way real chat apps allow.
 * All icons here are hand-drawn vectors -- no Unicode/emoji glyphs --
 * so they render identically on every system instead of showing up as
 * empty "tofu" boxes when a font is missing certain symbols.
 */
public class HistoryItem extends RoundedPanel {

    private static final Color TRASH_NORMAL = new Color(0xC9, 0x5B, 0x72);
    private static final Color TRASH_HOVER = new Color(0xE0, 0x2B, 0x4D);

    private boolean selected;
    private final JLabel titleLabel;
    private final JLabel timeLabel;
    private final JLabel deleteLabel;
    private final Runnable themeListener = this::applyTheme;

    public HistoryItem(String title, String time, Color dotColor, boolean selected,
                        Consumer<HistoryItem> onSelect, Consumer<HistoryItem> onDelete) {
        super(12);
        this.selected = selected;

        setLayout(new BorderLayout(8, 0));
        setBorder(new EmptyBorder(8, 10, 8, 8));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        setPreferredSize(new Dimension(230, 44));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel dot = new JLabel(new DotIcon(9, dotColor));
        dot.setBorder(new EmptyBorder(0, 0, 0, 4));

        titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        timeLabel = new JLabel(time);
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        timeLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        JPanel left = new JPanel(new BorderLayout(6, 0));
        left.setOpaque(false);
        left.add(dot, BorderLayout.WEST);
        left.add(titleLabel, BorderLayout.CENTER);

        deleteLabel = new JLabel(new TrashIcon(15, TRASH_NORMAL));
        deleteLabel.setBorder(new EmptyBorder(6, 8, 6, 4));
        deleteLabel.setPreferredSize(new Dimension(28, 30));
        deleteLabel.setHorizontalAlignment(SwingConstants.CENTER);
        deleteLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        deleteLabel.setToolTipText("Delete this chat");
        deleteLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                e.consume();
                int confirm = JOptionPane.showConfirmDialog(
                        HistoryItem.this,
                        "Delete this chat? This cannot be undone.",
                        "Delete Chat",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                if (confirm == JOptionPane.YES_OPTION) {
                    onDelete.accept(HistoryItem.this);
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                deleteLabel.setIcon(new TrashIcon(15, TRASH_HOVER));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                deleteLabel.setIcon(new TrashIcon(15, TRASH_NORMAL));
            }
        });

        JPanel rightWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightWrap.setOpaque(false);
        rightWrap.add(timeLabel);
        rightWrap.add(deleteLabel);

        add(left, BorderLayout.CENTER);
        add(rightWrap, BorderLayout.EAST);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onSelect.accept(HistoryItem.this);
            }
        });

        applyTheme();
        Theme.addListener(themeListener);
    }

    @Override
    public void removeNotify() {
        super.removeNotify();
        Theme.removeListener(themeListener);
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        applyTheme();
    }

    public void setTitleText(String title) {
        titleLabel.setText(title);
    }

    public void setTimeText(String time) {
        timeLabel.setText(time);
    }

    private void applyTheme() {
        setFillColor(selected ? Theme.historySelected() : null);
        titleLabel.setForeground(selected ? UIColors.PINK_DARK : Theme.textPrimary());
        timeLabel.setForeground(Theme.textSecondary());
        repaint();
    }
}
