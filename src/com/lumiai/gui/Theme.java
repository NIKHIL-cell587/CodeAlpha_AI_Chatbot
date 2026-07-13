package com.lumiai.gui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Tiny observable holding whether the UI is currently in dark mode.
 * Components register a listener so they can repaint themselves the
 * instant the sun/moon toggle in the header is flipped.
 */
public final class Theme {

    private static boolean dark = false;
    private static final List<Runnable> listeners = new ArrayList<>();

    private Theme() {
    }

    public static boolean isDark() {
        return dark;
    }

    public static void toggle() {
        dark = !dark;
        for (Runnable r : listeners) r.run();
    }

    public static void addListener(Runnable r) {
        listeners.add(r);
    }

    public static void removeListener(Runnable r) {
        listeners.remove(r);
    }

    public static Color appBg() {
        return dark ? UIColors.DARK_APP_BG : UIColors.LIGHT_APP_BG;
    }

    public static Color sidebarBg() {
        return dark ? UIColors.DARK_SIDEBAR_BG : UIColors.LIGHT_SIDEBAR_BG;
    }

    public static Color cardBg() {
        return dark ? UIColors.DARK_CARD_BG : UIColors.LIGHT_CARD_BG;
    }

    public static Color textPrimary() {
        return dark ? UIColors.DARK_TEXT_PRIMARY : UIColors.LIGHT_TEXT_PRIMARY;
    }

    public static Color textSecondary() {
        return dark ? UIColors.DARK_TEXT_SECONDARY : UIColors.LIGHT_TEXT_SECONDARY;
    }

    public static Color border() {
        return dark ? UIColors.DARK_BORDER : UIColors.LIGHT_BORDER;
    }

    public static Color historySelected() {
        return dark ? UIColors.DARK_HISTORY_SELECTED : UIColors.LIGHT_HISTORY_SELECTED;
    }

    public static Color inputBg() {
        return dark ? UIColors.DARK_INPUT_BG : UIColors.LIGHT_INPUT_BG;
    }
}
