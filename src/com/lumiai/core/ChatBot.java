package com.lumiai.core;

import com.lumiai.data.FAQRepository;
import com.lumiai.model.FAQEntry;
import com.lumiai.nlp.NLPProcessor;
import com.lumiai.nlp.SimilarityEngine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The brain of Lumi AI. Combines:
 *   - Rule-based responses for greetings / thanks / farewells (fast path)
 *   - A TF-IDF + cosine-similarity "machine learning" matcher against the
 *     FAQ knowledge base (semantic path)
 *   - A graceful fallback when nothing matches confidently
 *
 * Each FAQ's canonical question and every alternate phrasing are scored
 * as SEPARATE documents (rather than one merged blob per FAQ). This
 * avoids a classic TF-IDF pitfall: an FAQ with many alternate phrasings
 * would otherwise get "diluted" and lose to a shorter, less relevant
 * FAQ purely because the shorter one's key terms make up a bigger slice
 * of its (smaller) bag of words. Scoring phrasings independently and
 * taking each FAQ's BEST phrasing score fixes that.
 */
public class ChatBot {

    private static final double CONFIDENCE_THRESHOLD = 0.18;

    private final List<FAQEntry> faqs;
    private final SimilarityEngine engine;
    private final int[] phrasingToFaqIndex;

    public ChatBot() {
        this.faqs = FAQRepository.getAll();
        this.engine = new SimilarityEngine();

        List<String> trainingDocs = new ArrayList<>();
        List<Integer> owner = new ArrayList<>();
        for (int i = 0; i < faqs.size(); i++) {
            for (String phrasing : faqs.get(i).getAllPhrasings()) {
                trainingDocs.add(phrasing);
                owner.add(i);
            }
        }
        engine.fit(trainingDocs);

        this.phrasingToFaqIndex = new int[owner.size()];
        for (int i = 0; i < owner.size(); i++) {
            phrasingToFaqIndex[i] = owner.get(i);
        }
    }

    /**
     * Produces a response for the given user input. Tries simple
     * rule-based handling first (greetings, thanks, bye), then falls
     * back to the NLP similarity matcher.
     */
    public String getResponse(String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return "Please type something so I can help you.";
        }

        String ruleBased = handleRuleBased(userInput);
        if (ruleBased != null) {
            return ruleBased;
        }

        double[] phrasingScores = engine.score(userInput);

        double[] bestPerFaq = new double[faqs.size()];
        Arrays.fill(bestPerFaq, -1.0);
        for (int d = 0; d < phrasingScores.length; d++) {
            int faqIdx = phrasingToFaqIndex[d];
            if (phrasingScores[d] > bestPerFaq[faqIdx]) {
                bestPerFaq[faqIdx] = phrasingScores[d];
            }
        }

        int bestIndex = -1;
        double bestScore = -1.0;
        for (int i = 0; i < bestPerFaq.length; i++) {
            if (bestPerFaq[i] > bestScore) {
                bestScore = bestPerFaq[i];
                bestIndex = i;
            }
        }

        if (bestIndex >= 0 && bestScore >= CONFIDENCE_THRESHOLD) {
            return faqs.get(bestIndex).getAnswer();
        }

        return fallbackResponse();
    }

    private String handleRuleBased(String input) {
        List<String> tokens = NLPProcessor.tokenize(input);
        if (tokens.isEmpty()) return null;

        String joined = String.join(" ", tokens);

        if (joined.matches(".*\\b(hi|hello|hey|salam|assalamualaikum)\\b.*") && tokens.size() <= 4) {
            return "Hello! How can I help you today? Ask me anything about AI, Machine Learning, Deep Learning, or NLP.";
        }
        if (joined.matches(".*\\b(bye|goodbye|exit|quit|see you)\\b.*") && tokens.size() <= 4) {
            return "Goodbye! Have a great day. Come back anytime you have more questions.";
        }
        if (joined.matches(".*\\b(thanks|thank you|thank|shukriya)\\b.*") && tokens.size() <= 4) {
            return "You're welcome! Feel free to ask me anything else.";
        }
        if (joined.matches(".*\\bhow are you\\b.*")) {
            return "I'm just a program, but I'm running great and ready to help! How can I assist you today?";
        }
        return null;
    }

    private String fallbackResponse() {
        return "I'm not fully sure I understood that. Try asking about AI, Machine Learning, Deep Learning, "
                + "NLP, or type 'help' to see what I can answer.";
    }

    public List<FAQEntry> getFaqs() {
        return faqs;
    }
}
