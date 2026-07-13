package com.lumiai.gui;

import com.lumiai.core.ChatBot;
import com.lumiai.core.SessionManager;
import com.lumiai.model.ChatSession;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

/** Top-level window for the Lumi AI chatbot application. */
public class LumiAIFrame extends JFrame {

    public LumiAIFrame() {
        super("Lumi AI - Your Smart Assistant");

        ChatBot bot = new ChatBot();
        SessionManager sessionManager = new SessionManager();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setMinimumSize(new Dimension(820, 520));
        setLocationRelativeTo(null);
        setIconImage(buildIcon());

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UIColors.LIGHT_APP_BG);

        SidebarPanel sidebar = new SidebarPanel(sessionManager);
        ChatPanel chatPanel = new ChatPanel(bot, sessionManager);

        // Resume the most recent conversation if one exists, otherwise start a fresh one.
        ChatSession initialSession = sessionManager.hasSessions()
                ? sessionManager.getSessions().get(0)
                : sessionManager.createSession();

        sidebar.setOnSessionChange(chatPanel::loadSession);
        chatPanel.setOnSessionMutated(sidebar::refreshList);

        sidebar.setCurrentSession(initialSession);
        chatPanel.loadSession(initialSession);

        root.add(sidebar, BorderLayout.WEST);
        root.add(chatPanel, BorderLayout.CENTER);

        setContentPane(root);
        Theme.addListener(() -> root.setBackground(Theme.appBg()));
    }

    private Image buildIcon() {
        BufferedImage img = new BufferedImage(64, 64, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        new RobotIcon(64, UIColors.PINK_MAIN, Color.WHITE, UIColors.PINK_DARK).paintIcon(null, g2, 0, 0);
        g2.dispose();
        return img;
    }
}
