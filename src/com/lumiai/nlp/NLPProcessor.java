package com.lumiai.nlp;

import java.util.ArrayList;
import java.util.List;

/**
 * Lightweight NLP pipeline used to turn raw user input into a clean list
 * of stemmed keyword tokens. No external NLP libraries are used so the
 * project has zero dependencies and runs anywhere a JDK is installed.
 *
 * Pipeline stages:
 *   1. Lower-casing
 *   2. Punctuation / non-alphanumeric stripping
 *   3. Tokenization (whitespace split)
 *   4. Stop-word removal
 *   5. Light suffix-stripping stemming (Porter-style, simplified)
 */
public final class NLPProcessor {

    private NLPProcessor() {
    }

    /** Splits raw text into lower-case, punctuation-free tokens. */
    public static List<String> tokenize(String text) {
        List<String> tokens = new ArrayList<>();
        if (text == null) return tokens;

        String cleaned = text.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        if (cleaned.isEmpty()) return tokens;

        for (String t : cleaned.split(" ")) {
            if (!t.isEmpty()) tokens.add(t);
        }
        return tokens;
    }

    /** Removes common English stop-words from a token list. */
    public static List<String> removeStopWords(List<String> tokens) {
        List<String> result = new ArrayList<>();
        for (String t : tokens) {
            if (!StopWords.isStopWord(t)) result.add(t);
        }
        return result;
    }

    /**
     * Very small, dependency-free stemmer. It strips a handful of the
     * most common English suffixes so that "learning", "learns" and
     * "learn" all collapse to the same root for matching purposes.
     */
    public static String stem(String word) {
        if (word.length() <= 3) return word;

        String w = word;

        if (w.endsWith("ies") && w.length() > 4) {
            return w.substring(0, w.length() - 3) + "y";
        }
        if (w.endsWith("ing") && w.length() > 5) {
            return w.substring(0, w.length() - 3);
        }
        if (w.endsWith("edly") && w.length() > 6) {
            return w.substring(0, w.length() - 4);
        }
        if (w.endsWith("ed") && w.length() > 4) {
            return w.substring(0, w.length() - 2);
        }
        if (w.endsWith("es") && w.length() > 4) {
            return w.substring(0, w.length() - 2);
        }
        if (w.endsWith("s") && !w.endsWith("ss") && w.length() > 3) {
            return w.substring(0, w.length() - 1);
        }
        return w;
    }

    /** Full pipeline: text -> normalized, stemmed keyword tokens. */
    public static List<String> normalize(String text) {
        List<String> tokens = removeStopWords(tokenize(text));
        List<String> stemmed = new ArrayList<>();
        for (String t : tokens) {
            stemmed.add(stem(t));
        }
        return stemmed;
    }
}
