package com.lumiai.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents one saved conversation thread, the same way ChatGPT-style
 * apps keep a separate, switchable history entry per conversation.
 * A session starts with a generic "New Chat" title and automatically
 * renames itself to the first thing the user asks, once they ask it.
 */
public class ChatSession implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id;
    private String title;
    private final LocalDateTime createdAt;
    private final List<Message> messages = new ArrayList<>();
    private boolean titleLocked = false;

    public ChatSession(String title) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void addMessage(Message m) {
        messages.add(m);
    }

    /**
     * Renames the session from "New Chat" to a short preview of the
     * user's first real question, exactly once. Subsequent calls are
     * ignored so the title doesn't keep changing as the chat grows.
     */
    public void maybeAutoTitle(String firstUserText) {
        if (titleLocked) return;
        String trimmed = firstUserText.trim();
        if (trimmed.isEmpty()) return;
        if (trimmed.length() > 32) {
            trimmed = trimmed.substring(0, 32).trim() + "...";
        }
        // Capitalize first letter for a tidier sidebar look.
        this.title = Character.toUpperCase(trimmed.charAt(0)) + trimmed.substring(1);
        this.titleLocked = true;
    }

    public boolean isEmpty() {
        return messages.isEmpty();
    }
}
