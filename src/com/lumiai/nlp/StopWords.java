package com.lumiai.nlp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * A small English stop-word list used to filter out low-information
 * words before similarity scoring is performed.
 */
public final class StopWords {

    private static final Set<String> WORDS = new HashSet<>(Arrays.asList(
            "a", "an", "the", "is", "are", "am", "was", "were", "be", "been", "being",
            "do", "does", "did", "doing", "have", "has", "had", "having",
            "i", "you", "he", "she", "it", "we", "they", "me", "him", "her", "us", "them",
            "my", "your", "his", "its", "our", "their", "this", "that", "these", "those",
            "to", "of", "in", "on", "at", "by", "for", "with", "about", "against",
            "between", "into", "through", "during", "before", "after", "above", "below",
            "from", "up", "down", "out", "off", "over", "under", "again", "further",
            "then", "once", "here", "there", "when", "where", "why", "how",
            "all", "any", "both", "each", "few", "more", "most", "other", "some", "such",
            "no", "nor", "not", "only", "own", "same", "so", "than", "too", "very",
            "can", "will", "just", "should", "now", "and", "or", "but", "if", "as",
            "what", "which", "who", "whom", "please", "tell", "explain", "let", "know",
            "would", "could", "shall", "must", "also", "like", "want", "need"
    ));

    private StopWords() {
    }

    public static boolean isStopWord(String word) {
        return WORDS.contains(word);
    }
}
