package com.lumiai.model;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single chat message exchanged between the user and the bot.
 */
public class Message implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum Sender { BOT, USER }

    private final Sender sender;
    private final String text;
    private final LocalTime time;

    public Message(Sender sender, String text) {
        this.sender = sender;
        this.text = text;
        this.time = LocalTime.now();
    }

    public Sender getSender() {
        return sender;
    }

    public String getText() {
        return text;
    }

    public String getFormattedTime() {
        return time.format(DateTimeFormatter.ofPattern("hh:mm a"));
    }
}
