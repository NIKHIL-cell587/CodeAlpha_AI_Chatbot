package com.lumiai.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents one FAQ record: a category, the canonical question, a list
 * of alternate ways users might phrase the same question (used to build
 * a richer training/matching corpus), and the answer text.
 */
public class FAQEntry {

    private final String category;
    private final String question;
    private final List<String> alternatePhrasings;
    private final String answer;

    public FAQEntry(String category, String question, List<String> alternatePhrasings, String answer) {
        this.category = category;
        this.question = question;
        this.alternatePhrasings = alternatePhrasings;
        this.answer = answer;
    }

    public String getCategory() {
        return category;
    }

    public String getQuestion() {
        return question;
    }

    public List<String> getAlternatePhrasings() {
        return alternatePhrasings;
    }

    public String getAnswer() {
        return answer;
    }

    /** Combines the canonical question with all alternates into one training document. */
    public String asTrainingDocument() {
        StringBuilder sb = new StringBuilder(question);
        for (String alt : alternatePhrasings) {
            sb.append(" . ").append(alt);
        }
        return sb.toString();
    }

    /**
     * Returns the canonical question and every alternate phrasing as
     * SEPARATE strings (rather than one combined blob). Scoring each
     * phrasing independently avoids a TF-IDF pitfall where an FAQ with
     * many alternates gets "diluted" and loses to a shorter, unrelated
     * FAQ purely because the shorter one's key terms make up a larger
     * fraction of its (smaller) bag of words.
     */
    public List<String> getAllPhrasings() {
        List<String> all = new ArrayList<>();
        all.add(question);
        all.addAll(alternatePhrasings);
        return all;
    }
}
