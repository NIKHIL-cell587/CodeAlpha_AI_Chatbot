package com.lumiai.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.function.Consumer;

/**
 * The empty-state screen shown across the WHOLE chat area when a
 * conversation has no messages yet -- not a chat bubble. This mirrors
 * how most modern chat apps greet you with a big centered welcome
 * instead of a fake "first message" from the bot.
 */
public class WelcomePanel extends JPanel {

    private static final String[] SUGGESTIONS = {
            "What is Artificial Intelligence?",
            "What is the capital of Pakistan?",
            "What is the speed of light?",
            "Tell me a joke"
    };

    private final JLabel heading;
    private final JLabel subtitle;

    public WelcomePanel(Consumer<String> onSuggestionClicked) {
        setOpaque(false);
        setLayout(new GridBagLayout());

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel avatar = new JLabel(new RobotIcon(72, UIColors.PINK_MAIN, Color.WHITE, UIColors.PINK_DARK));
        avatar.setAlignmentX(Component.CENTER_ALIGNMENT);
        avatar.setBorder(new EmptyBorder(0, 0, 18, 0));

        heading = new JLabel("Hello! How can I help you today?");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        subtitle = new JLabel("Ask about AI, Machine Learning, NLP, Geography, History, Science -- or just chat with me!");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setBorder(new EmptyBorder(8, 0, 24, 0));

        JPanel chipRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        chipRow.setOpaque(false);
        chipRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        for (String suggestion : SUGGESTIONS) {
            chipRow.add(buildChip(suggestion, onSuggestionClicked));
        }

        content.add(avatar);
        content.add(heading);
        content.add(subtitle);
        content.add(chipRow);

        add(content);

        applyTheme();
        Theme.addListener(this::applyTheme);
    }

    private JButton buildChip(String text, Consumer<String> onClick) {
        RoundedButton chip = new RoundedButton(text, 16);
        chip.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chip.setPreferredSize(new Dimension(text.length() * 7 + 36, 34));
        chip.addActionListener(e -> onClick.accept(text));
        return chip;
    }

    private void applyTheme() {
        heading.setForeground(Theme.textPrimary());
        subtitle.setForeground(Theme.textSecondary());
        repaint();
    }
}
