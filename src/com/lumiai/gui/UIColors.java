package com.lumiai.gui;

import java.awt.Color;

/**
 * Central color palette for the Lumi AI interface, mirroring the
 * pink/rose "Lumi AI" design reference (light theme) plus a matching
 * dark theme used when the sun/moon toggle is switched.
 */
public final class UIColors {

    private UIColors() {
    }

    // ---- Brand pinks (shared across themes) ----
    public static final Color PINK_DARK = new Color(0xF2, 0x4E, 0x8C);
    public static final Color PINK_MAIN = new Color(0xFF, 0x6F, 0x9F);
    public static final Color PINK_LIGHT = new Color(0xFF, 0x9A, 0xC0);
    public static final Color PINK_PALE = new Color(0xFF, 0xE3, 0xEE);
    public static final Color PINK_BUBBLE = new Color(0xFF, 0xD8, 0xE7);
    public static final Color GOLD_ACCENT = new Color(0xFF, 0xC9, 0x4D);

    // ---- Light theme ----
    public static final Color LIGHT_APP_BG = new Color(0xFF, 0xF3, 0xF7);
    public static final Color LIGHT_SIDEBAR_BG = new Color(0xFF, 0xFB, 0xFD);
    public static final Color LIGHT_CARD_BG = Color.WHITE;
    public static final Color LIGHT_TEXT_PRIMARY = new Color(0x3A, 0x2C, 0x35);
    public static final Color LIGHT_TEXT_SECONDARY = new Color(0x9A, 0x8A, 0x95);
    public static final Color LIGHT_BORDER = new Color(0xF3, 0xDD, 0xE6);
    public static final Color LIGHT_HISTORY_SELECTED = new Color(0xFF, 0xE9, 0xF1);
    public static final Color LIGHT_INPUT_BG = Color.WHITE;

    // ---- Dark theme ----
    public static final Color DARK_APP_BG = new Color(0x23, 0x1B, 0x24);
    public static final Color DARK_SIDEBAR_BG = new Color(0x2A, 0x20, 0x2C);
    public static final Color DARK_CARD_BG = new Color(0x35, 0x29, 0x37);
    public static final Color DARK_TEXT_PRIMARY = new Color(0xF3, 0xEA, 0xEF);
    public static final Color DARK_TEXT_SECONDARY = new Color(0xB8, 0xA5, 0xB0);
    public static final Color DARK_BORDER = new Color(0x47, 0x38, 0x49);
    public static final Color DARK_HISTORY_SELECTED = new Color(0x42, 0x30, 0x3C);
    public static final Color DARK_INPUT_BG = new Color(0x35, 0x29, 0x37);
}
