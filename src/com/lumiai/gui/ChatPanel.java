package com.lumiai.gui;

import com.lumiai.core.ChatBot;
import com.lumiai.core.SessionManager;
import com.lumiai.model.ChatSession;
import com.lumiai.model.Message;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

/** The right-hand chat surface: header bar, message thread, and message composer. */
public class ChatPanel extends JPanel {

    private static final String PLACEHOLDER = "Type your message here...";

    private final ChatBot bot;
    private final SessionManager manager;
    private final JPanel messageList;
    private final JScrollPane scrollPane;
    private final WelcomePanel welcomePanel;
    private final JPanel centerWrap;
    private final JTextField inputField;
    private final RoundedPanel rootCard;
    private final RoundedPanel headerCard;
    private final RoundedPanel inputCard;
    private final JLabel menuIconLabel;
    private final JLabel emojiIconLabel;

    private ChatSession currentSession;
    private Runnable onSessionMutated;
    private boolean showingWelcome = true;

    public ChatPanel(ChatBot bot, SessionManager manager) {
        this.bot = bot;
        this.manager = manager;
        setOpaque(false);
        setLayout(new BorderLayout(0, 12));
        setBorder(new EmptyBorder(20, 12, 20, 20));

        rootCard = new RoundedPanel(22);
        rootCard.setLayout(new BorderLayout(0, 10));
        rootCard.setBorder(new EmptyBorder(0, 0, 14, 0));

        headerCard = buildHeaderBar();
        rootCard.add(headerCard, BorderLayout.NORTH);
        menuIconLabel = (JLabel) headerCard.getClientProperty("menuLabel");

        messageList = new JPanel();
        messageList.setOpaque(false);
        messageList.setLayout(new BoxLayout(messageList, BoxLayout.Y_AXIS));
        messageList.setBorder(new EmptyBorder(8, 4, 8, 4));
        messageList.add(Box.createVerticalGlue());

        scrollPane = new JScrollPane(messageList,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(14);

        // The welcome screen spans the WHOLE chat box (not a chat bubble) and
        // is shown only while the current session has no real messages yet.
        welcomePanel = new WelcomePanel(this::sendText);

        centerWrap = new JPanel(new BorderLayout());
        centerWrap.setOpaque(false);
        centerWrap.add(welcomePanel, BorderLayout.CENTER);
        rootCard.add(centerWrap, BorderLayout.CENTER);

        inputCard = buildInputBar();
        emojiIconLabel = (JLabel) inputCard.getClientProperty("emojiLabel");
        JPanel inputWrap = new JPanel(new BorderLayout());
        inputWrap.setOpaque(false);
        inputWrap.setBorder(new EmptyBorder(0, 14, 0, 14));
        inputWrap.add(inputCard, BorderLayout.CENTER);
        rootCard.add(inputWrap, BorderLayout.SOUTH);

        add(rootCard, BorderLayout.CENTER);

        inputField = (JTextField) inputCard.getClientProperty("inputField");

        applyTheme();
        Theme.addListener(this::applyTheme);
    }

    /** Called once by the frame so the sidebar can refresh when a session's title/time changes. */
    public void setOnSessionMutated(Runnable onSessionMutated) {
        this.onSessionMutated = onSessionMutated;
    }

    /** Switches the visible conversation to the given session, restoring its saved messages. */
    public void loadSession(ChatSession session) {
        this.currentSession = session;
        messageList.removeAll();
        messageList.add(Box.createVerticalGlue());

        if (session.isEmpty()) {
            showWelcomeView();
        } else {
            for (Message m : session.getMessages()) {
                renderBubble(m);
            }
            showConversationView();
        }

        messageList.revalidate();
        messageList.repaint();
        scrollToBottom();
    }

    private void showWelcomeView() {
        if (showingWelcome) return;
        centerWrap.removeAll();
        centerWrap.add(welcomePanel, BorderLayout.CENTER);
        centerWrap.revalidate();
        centerWrap.repaint();
        showingWelcome = true;
    }

    private void showConversationView() {
        if (!showingWelcome) return;
        centerWrap.removeAll();
        centerWrap.add(scrollPane, BorderLayout.CENTER);
        centerWrap.revalidate();
        centerWrap.repaint();
        showingWelcome = false;
    }

    // ---------------------------------------------------------------- header

    private RoundedPanel buildHeaderBar() {
        RoundedPanel header = new RoundedPanel(18);
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(12, 16, 12, 16));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.setOpaque(false);
        JLabel avatar = new JLabel(new RobotIcon(40, UIColors.PINK_MAIN, Color.WHITE, UIColors.PINK_DARK));

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        titleRow.setOpaque(false);
        JLabel title = new JLabel("Lumi AI");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(UIColors.LIGHT_TEXT_PRIMARY);

        JLabel badge = new JLabel(" AI ");
        badge.setOpaque(true);
        badge.setBackground(UIColors.PINK_MAIN);
        badge.setForeground(Color.WHITE);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 10));

        titleRow.add(title);
        titleRow.add(badge);

        JLabel subtitle = new JLabel("Your intelligent assistant");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        subtitle.setForeground(UIColors.LIGHT_TEXT_SECONDARY);

        titleBlock.add(titleRow);
        titleBlock.add(subtitle);

        left.add(avatar);
        left.add(titleBlock);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 0));
        right.setOpaque(false);
        right.add(new ToggleSwitch());
        JLabel menu = new JLabel(new ThreeDotsIcon(18, UIColors.LIGHT_TEXT_SECONDARY));
        right.add(menu);

        header.add(left, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        header.putClientProperty("titleLabel", title);
        header.putClientProperty("subtitleLabel", subtitle);
        header.putClientProperty("menuLabel", menu);
        return header;
    }

    // ----------------------------------------------------------------- input

    private RoundedPanel buildInputBar() {
        RoundedPanel bar = new RoundedPanel(24);
        bar.setLayout(new BorderLayout(10, 0));
        bar.setBorder(new EmptyBorder(6, 16, 6, 8));
        bar.setPreferredSize(new Dimension(10, 52));

        JTextField field = new JTextField(PLACEHOLDER);
        field.setBorder(null);
        field.setOpaque(false);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(UIColors.LIGHT_TEXT_SECONDARY);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(PLACEHOLDER)) {
                    field.setText("");
                    field.setForeground(Theme.textPrimary());
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(PLACEHOLDER);
                    field.setForeground(Theme.textSecondary());
                }
            }
        });
        field.addActionListener(this::onSend);

        JLabel emoji = new JLabel(new SmileyIcon(20, UIColors.LIGHT_TEXT_SECONDARY));
        emoji.setBorder(new EmptyBorder(0, 0, 0, 6));

        CircleIconButton sendBtn = new CircleIconButton(new SendIcon(16, Color.WHITE), 38);
        sendBtn.addActionListener(this::onSend);

        bar.add(field, BorderLayout.CENTER);

        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightControls.setOpaque(false);
        rightControls.add(emoji);
        rightControls.add(sendBtn);
        bar.add(rightControls, BorderLayout.EAST);

        bar.putClientProperty("inputField", field);
        bar.putClientProperty("emojiLabel", emoji);
        return bar;
    }

    /** Used both by the composer's send button/Enter key, and by welcome-screen suggestion chips. */
    private void sendText(String text) {
        inputField.setText(text);
        onSend(null);
    }

    private void onSend(ActionEvent e) {
        if (currentSession == null) return;
        String text = inputField.getText().trim();
        if (text.isEmpty() || text.equals(PLACEHOLDER)) return;

        // Capture the session this exchange belongs to. The bot's reply is
        // delayed (Timer below), and the user may switch or delete chats
        // in the meantime -- the reply must still land in THIS session,
        // never whatever happens to be on screen when the timer fires.
        final ChatSession targetSession = currentSession;

        boolean firstUserMessage = targetSession.getMessages().stream()
                .noneMatch(m -> m.getSender() == Message.Sender.USER);

        if (targetSession.isEmpty()) {
            showConversationView();
        }

        targetSession.maybeAutoTitle(text);
        Message userMsg = new Message(Message.Sender.USER, text);
        targetSession.addMessage(userMsg);
        renderBubble(userMsg);
        inputField.setText("");
        manager.persist();

        if (firstUserMessage && onSessionMutated != null) {
            onSessionMutated.run();
        }

        Timer timer = new Timer(550, evt -> {
            String reply = bot.getResponse(text);
            Message botMsg = new Message(Message.Sender.BOT, reply);
            targetSession.addMessage(botMsg);
            if (targetSession == currentSession) {
                renderBubble(botMsg);
            }
            manager.persist();
        });
        timer.setRepeats(false);
        timer.start();
    }

    // --------------------------------------------------------------- helpers

    private void renderBubble(Message message) {
        ChatBubble bubble = new ChatBubble(message);
        bubble.setAlignmentX(Component.LEFT_ALIGNMENT);
        int glueIndex = Math.max(0, messageList.getComponentCount() - 1);
        messageList.add(bubble, glueIndex);
        messageList.revalidate();
        scrollToBottom();
    }

    private void scrollToBottom() {
        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = scrollPane.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    private void applyTheme() {
        rootCard.setFillColor(Theme.appBg());
        headerCard.setFillColor(Theme.cardBg());
        inputCard.setFillColor(Theme.inputBg());
        inputCard.setBorderColor(Theme.border());

        Object t = headerCard.getClientProperty("titleLabel");
        if (t instanceof JLabel) ((JLabel) t).setForeground(Theme.textPrimary());
        Object s = headerCard.getClientProperty("subtitleLabel");
        if (s instanceof JLabel) ((JLabel) s).setForeground(Theme.textSecondary());
        if (menuIconLabel != null) menuIconLabel.setIcon(new ThreeDotsIcon(18, Theme.textSecondary()));
        if (emojiIconLabel != null) emojiIconLabel.setIcon(new SmileyIcon(20, Theme.textSecondary()));

        if (!inputField.getText().equals(PLACEHOLDER)) {
            inputField.setForeground(Theme.textPrimary());
        } else {
            inputField.setForeground(Theme.textSecondary());
        }
        repaint();
    }
}
