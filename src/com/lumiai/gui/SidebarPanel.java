package com.lumiai.gui;

import com.lumiai.core.SessionManager;
import com.lumiai.model.ChatSession;
import com.lumiai.util.TimeUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * The left navigation column: brand header, "+ New Chat" button, and a
 * dynamic, ChatGPT-style chat history list backed by {@link SessionManager}.
 * Every saved conversation is selectable and deletable from here.
 */
public class SidebarPanel extends RoundedPanel {

    private JPanel historyList;
    private final Map<HistoryItem, ChatSession> itemToSession = new LinkedHashMap<>();
    private final SessionManager manager;
    private Consumer<ChatSession> onSessionChange;
    private ChatSession currentSession;

    private static final Color[] DOT_COLORS = {
            UIColors.PINK_MAIN, new Color(0xFF, 0xA5, 0x4D), new Color(0xB3, 0x7B, 0xE8),
            new Color(0x5B, 0x9B, 0xF0), new Color(0x4D, 0xC9, 0xB0), new Color(0x6C, 0xB6, 0xF0),
            new Color(0x6E, 0xD0, 0x8C), UIColors.PINK_MAIN
    };

    public SidebarPanel(SessionManager manager) {
        super(0);
        this.manager = manager;
        setPreferredSize(new Dimension(270, 10));
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 16, 16, 16));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildHistorySection(), BorderLayout.CENTER);
        add(buildMascotFooter(), BorderLayout.SOUTH);

        applyTheme();
        Theme.addListener(this::applyTheme);
    }

    /** Called by the frame once, to react whenever the active session changes (new/select/delete). */
    public void setOnSessionChange(Consumer<ChatSession> onSessionChange) {
        this.onSessionChange = onSessionChange;
    }

    /** Rebuilds the visible list from whatever sessions currently exist in the manager. */
    public void refreshList() {
        historyList.removeAll();
        itemToSession.clear();

        int i = 0;
        for (ChatSession session : manager.getSessions()) {
            boolean selected = session == currentSession;
            Color dot = DOT_COLORS[i % DOT_COLORS.length];
            String time = TimeUtil.relative(session.getCreatedAt());

            HistoryItem item = new HistoryItem(session.getTitle(), time, dot, selected,
                    this::handleSelect, this::handleDelete);
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            itemToSession.put(item, session);
            historyList.add(item);
            historyList.add(Box.createVerticalStrut(6));
            i++;
        }
        historyList.revalidate();
        historyList.repaint();
    }

    /** Marks the given session selected in the UI (e.g. right after creating it). */
    public void setCurrentSession(ChatSession session) {
        this.currentSession = session;
        refreshList();
    }

    private void handleSelect(HistoryItem item) {
        ChatSession session = itemToSession.get(item);
        if (session == null || session == currentSession) return;
        currentSession = session;
        refreshList();
        if (onSessionChange != null) onSessionChange.accept(session);
    }

    private void handleDelete(HistoryItem item) {
        ChatSession session = itemToSession.get(item);
        if (session == null) return;

        boolean wasCurrent = session == currentSession;
        manager.deleteSession(session);

        if (wasCurrent) {
            if (manager.hasSessions()) {
                currentSession = manager.getSessions().get(0);
            } else {
                currentSession = manager.createSession();
            }
            refreshList();
            if (onSessionChange != null) onSessionChange.accept(currentSession);
        } else {
            refreshList();
        }
    }

    private void handleNewChat() {
        ChatSession session = manager.createSession();
        currentSession = session;
        refreshList();
        if (onSessionChange != null) onSessionChange.accept(session);
    }

    // ---------------------------------------------------------------- header

    private JPanel buildHeader() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel brandRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        brandRow.setOpaque(false);
        JLabel avatar = new JLabel(new RobotIcon(38, UIColors.PINK_MAIN, Color.WHITE, UIColors.PINK_DARK));

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Lumi AI");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(UIColors.PINK_DARK);
        JLabel subtitle = new JLabel("Your Smart Assistant");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subtitle.setForeground(UIColors.PINK_LIGHT);
        titleBlock.add(title);
        titleBlock.add(subtitle);

        brandRow.add(avatar);
        brandRow.add(titleBlock);

        RoundedButton newChatBtn = new RoundedButton("+  New Chat", 16);
        newChatBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        newChatBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        newChatBtn.setPreferredSize(new Dimension(220, 38));
        newChatBtn.addActionListener(e -> handleNewChat());

        JPanel btnWrap = new JPanel(new BorderLayout());
        btnWrap.setOpaque(false);
        btnWrap.setBorder(new EmptyBorder(14, 0, 6, 0));
        btnWrap.add(newChatBtn, BorderLayout.CENTER);

        panel.add(brandRow);
        panel.add(btnWrap);
        return panel;
    }

    private JPanel buildHistorySection() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.setBorder(new EmptyBorder(10, 0, 0, 0));

        JLabel header = new JLabel("Chat History");
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setForeground(UIColors.LIGHT_TEXT_SECONDARY);
        header.setBorder(new EmptyBorder(0, 4, 8, 0));
        wrap.add(header, BorderLayout.NORTH);

        historyList = new JPanel();
        historyList.setOpaque(false);
        historyList.setLayout(new BoxLayout(historyList, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(historyList,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);

        wrap.add(scroll, BorderLayout.CENTER);
        return wrap;
    }

    private JPanel buildMascotFooter() {
        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setPreferredSize(new Dimension(230, 100));
        footer.setLayout(new GridBagLayout());
        JLabel mascot = new JLabel(new RobotIcon(64, UIColors.PINK_MAIN, Color.WHITE, UIColors.PINK_DARK));
        footer.add(mascot);
        return footer;
    }

    private void applyTheme() {
        setFillColor(Theme.sidebarBg());
        repaint();
    }
}
