package com.lumiai.gui;

import com.lumiai.model.Message;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Renders a single chat message as a rounded "bubble" row, with the
 * bot avatar + white bubble aligned left, or a pink bubble aligned
 * right for the user -- matching the reference chat layout.
 */
public class ChatBubble extends JPanel {

    private final RoundedPanel bubble;
    private final JLabel textLabel;
    private final JLabel timeLabel;
    private final boolean isBot;

    private final Runnable themeListener = this::applyTheme;

    public ChatBubble(Message message) {
        this.isBot = message.getSender() == Message.Sender.BOT;
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(6, 12, 6, 12));

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.X_AXIS));

        bubble = new RoundedPanel(18);
        bubble.setLayout(new BoxLayout(bubble, BoxLayout.Y_AXIS));
        bubble.setBorder(new EmptyBorder(10, 14, 8, 14));

        textLabel = new JLabel(wrapHtml(message.getText()));
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        timeLabel = new JLabel(message.getFormattedTime());
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));

        JPanel timeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        timeRow.setOpaque(false);
        timeRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        timeRow.setBorder(new EmptyBorder(4, 0, 0, 0));
        timeRow.add(timeLabel);
        if (!isBot) {
            timeRow.add(new JLabel(new CheckIcon(9, UIColors.PINK_LIGHT)));
        }

        bubble.add(textLabel);
        bubble.add(timeRow);

        if (isBot) {
            JLabel avatar = new JLabel(new RobotIcon(34, UIColors.PINK_MAIN, Color.WHITE, UIColors.PINK_DARK));
            avatar.setBorder(new EmptyBorder(2, 0, 0, 8));
            avatar.setAlignmentY(Component.TOP_ALIGNMENT);
            content.add(avatar);
            content.add(bubble);
            content.add(Box.createHorizontalGlue());
            add(content, BorderLayout.WEST);
        } else {
            content.add(Box.createHorizontalGlue());
            content.add(bubble);
            add(content, BorderLayout.EAST);
        }

        applyTheme();
        Theme.addListener(themeListener);
    }

    @Override
    public void removeNotify() {
        super.removeNotify();
        Theme.removeListener(themeListener);
    }

    @Override
    public Dimension getMaximumSize() {
        // Height must never exceed what the content actually needs --
        // otherwise BoxLayout.Y_AXIS in the message list can stretch
        // bubbles to fill leftover vertical space instead of leaving
        // that space to the trailing glue component.
        return new Dimension(Integer.MAX_VALUE, getPreferredSize().height);
    }

    private String wrapHtml(String text) {
        String escaped = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        return "<html><body style='width:300px'>" + escaped + "</body></html>";
    }

    private void applyTheme() {
        if (isBot) {
            bubble.setFillColor(Theme.cardBg());
            bubble.setBorderColor(Theme.border());
            textLabel.setForeground(Theme.textPrimary());
        } else {
            bubble.setFillColor(Theme.isDark() ? UIColors.PINK_DARK.darker() : UIColors.PINK_BUBBLE);
            bubble.setBorderColor(null);
            textLabel.setForeground(Theme.isDark() ? Color.WHITE : UIColors.PINK_DARK);
        }
        timeLabel.setForeground(Theme.textSecondary());
        repaint();
    }
}
