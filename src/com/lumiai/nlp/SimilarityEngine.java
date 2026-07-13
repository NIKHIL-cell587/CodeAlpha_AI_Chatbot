package com.lumiai.nlp;

import java.util.*;

/**
 * A minimal TF-IDF + Cosine Similarity engine.
 *
 * This is the "machine learning logic" layer of the chatbot: every FAQ
 * question is represented as a weighted term vector (TF-IDF) built from
 * the whole FAQ corpus, and an incoming user message is scored against
 * every FAQ vector using cosine similarity. The highest scoring FAQ
 * above a confidence threshold is returned as the matched answer.
 *
 * No external ML/NLP libraries are required -- everything is plain Java.
 */
public class SimilarityEngine {

    private final List<List<String>> corpusTokens = new ArrayList<>();
    private final Map<String, Double> idf = new HashMap<>();
    private final List<Map<String, Double>> documentVectors = new ArrayList<>();

    /**
     * Builds the vocabulary, IDF table and per-document TF-IDF vectors
     * for a corpus of documents (each document is raw text, e.g. a FAQ
     * question plus any alternate phrasings joined together).
     */
    public void fit(List<String> documents) {
        corpusTokens.clear();
        idf.clear();
        documentVectors.clear();

        for (String doc : documents) {
            corpusTokens.add(NLPProcessor.normalize(doc));
        }

        int totalDocs = corpusTokens.size();
        Map<String, Integer> docFrequency = new HashMap<>();

        for (List<String> tokens : corpusTokens) {
            Set<String> unique = new HashSet<>(tokens);
            for (String term : unique) {
                docFrequency.merge(term, 1, Integer::sum);
            }
        }

        for (Map.Entry<String, Integer> e : docFrequency.entrySet()) {
            // Smoothed IDF so unseen-in-future terms never produce a hard zero.
            double value = Math.log((double) (totalDocs + 1) / (e.getValue() + 1)) + 1.0;
            idf.put(e.getKey(), value);
        }

        for (List<String> tokens : corpusTokens) {
            documentVectors.add(vectorize(tokens));
        }
    }

    /** Builds a TF-IDF vector for a single token list against the fitted IDF table. */
    public Map<String, Double> vectorize(List<String> tokens) {
        Map<String, Double> tf = new HashMap<>();
        if (tokens.isEmpty()) return tf;

        for (String t : tokens) {
            tf.merge(t, 1.0, Double::sum);
        }
        double total = tokens.size();

        Map<String, Double> vector = new HashMap<>();
        for (Map.Entry<String, Double> e : tf.entrySet()) {
            double termFreq = e.getValue() / total;
            double inverseDocFreq = idf.getOrDefault(e.getKey(), Math.log(corpusTokens.size() + 1) + 1.0);
            vector.put(e.getKey(), termFreq * inverseDocFreq);
        }
        return vector;
    }

    /** Cosine similarity between two sparse TF-IDF vectors. */
    public double cosineSimilarity(Map<String, Double> a, Map<String, Double> b) {
        if (a.isEmpty() || b.isEmpty()) return 0.0;

        double dot = 0.0;
        for (Map.Entry<String, Double> e : a.entrySet()) {
            Double bv = b.get(e.getKey());
            if (bv != null) dot += e.getValue() * bv;
        }

        double normA = 0.0;
        for (double v : a.values()) normA += v * v;
        double normB = 0.0;
        for (double v : b.values()) normB += v * v;

        if (normA == 0.0 || normB == 0.0) return 0.0;
        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    /**
     * Scores a raw user query against every fitted document.
     * Returns scores in the same order the documents were fit in.
     */
    public double[] score(String query) {
        Map<String, Double> queryVector = vectorize(NLPProcessor.normalize(query));
        double[] scores = new double[documentVectors.size()];
        for (int i = 0; i < documentVectors.size(); i++) {
            scores[i] = cosineSimilarity(queryVector, documentVectors.get(i));
        }
        return scores;
    }
}
