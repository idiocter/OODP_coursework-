package com.quiz.service;

/**
 * Standard implementation of ScoreCalculator.
 * <p>
 * Implements standard scoring logic with a 50% pass threshold
 * and trimmed mean calculation for overall scores.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Only handles score calculations</li>
 *   <li><b>Open/Closed (OCP)</b> - Extends ScoreCalculator interface</li>
 *   <li><b>Liskov Substitution (LSP)</b> - Can substitute ScoreCalculator</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see ScoreCalculator
 */
public class StandardScoreCalculator implements ScoreCalculator {

    /** Pass the threshold as a percentage (default 50%) */
    private static final double PASS_THRESHOLD = 50.0;

    /**
     * {@inheritDoc}
     * <p>
     * Calculates trimmed mean by excluding highest and lowest scores.
     * </p>
     */
    @Override
    public double calculateOverallScore(int[] scores) {
        if (scores == null || scores.length < 3) {
            return 0.0;
        }

        int sum = 0;
        int min = scores[0];
        int max = scores[0];

        // Find sum, min, and max in a single pass
        for (int score : scores) {
            sum += score;
            if (score < min) min = score;
            if (score > max) max = score;
        }

        // Calculate trimmed mean
        return (double) (sum - min - max) / (scores.length - 2);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Uses 50% as the pass threshold.
     * </p>
     */
    @Override
    public boolean isPassed(int score, int total) {
        if (total <= 0) return false;
        return calculatePercentage(score, total) >= PASS_THRESHOLD;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double calculatePercentage(int score, int total) {
        if (total <= 0) return 0.0;
        return (double) score / total * 100;
    }
}

