package com.lumiai;

import com.lumiai.gui.LumiAIFrame;

import javax.swing.*;

/**
 * Application entry point.
 *
 * Run with:
 *   java -cp out com.lumiai.Main
 * or simply double-click the packaged LumiAIChatbot.jar
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // fall back to the default cross-platform look and feel
            }
            LumiAIFrame frame = new LumiAIFrame();
            frame.setVisible(true);
        });
    }
}
