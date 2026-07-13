package com.lumiai.core;

import com.lumiai.model.ChatSession;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Owns the full list of {@link ChatSession} threads, the same way a
 * real chat app keeps every past conversation switchable from a
 * sidebar. Sessions are persisted to a small file under the user's
 * home directory so chat history survives closing and reopening the
 * app, not just navigating within one run.
 */
public class SessionManager {

    private static final Path STORE_DIR = Paths.get(System.getProperty("user.home"), ".lumiai");
    private static final Path STORE_FILE = STORE_DIR.resolve("chat_history.dat");

    private final List<ChatSession> sessions = new ArrayList<>();

    public SessionManager() {
        load();
    }

    public List<ChatSession> getSessions() {
        return sessions;
    }

    /** Creates a brand-new, empty "New Chat" session at the top of the list and persists it. */
    public ChatSession createSession() {
        ChatSession session = new ChatSession("New Chat");
        sessions.add(0, session);
        save();
        return session;
    }

    public void deleteSession(ChatSession session) {
        sessions.remove(session);
        save();
    }

    /** Call after every change to a session's messages/title so it survives a restart. */
    public void persist() {
        save();
    }

    public boolean hasSessions() {
        return !sessions.isEmpty();
    }

    @SuppressWarnings("unchecked")
    private void load() {
        if (!Files.exists(STORE_FILE)) return;
        try (ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(STORE_FILE.toFile())))) {
            Object obj = in.readObject();
            if (obj instanceof List) {
                sessions.addAll((List<ChatSession>) obj);
            }
        } catch (Exception e) {
            // Corrupt or incompatible history file -- start fresh rather than crash the app.
            System.err.println("Could not load chat history, starting fresh: " + e.getMessage());
        }
    }

    private void save() {
        try {
            Files.createDirectories(STORE_DIR);
            try (ObjectOutputStream out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(STORE_FILE.toFile())))) {
                out.writeObject(sessions);
            }
        } catch (IOException e) {
            System.err.println("Could not save chat history: " + e.getMessage());
        }
    }
}
