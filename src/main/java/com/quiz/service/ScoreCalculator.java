package com.quiz.service;

/**
 * Interface for calculating scores.
 * <p>
 * This interface demonstrates the Interface Segregation Principle (ISP)
 * by providing a focused interface for score calculation that can be
 * implemented differently based on scoring requirements.
 * </p>
 *
 * <h3>SOLID Principles:</h3>
 * <ul>
 *   <li><b>Interface Segregation (ISP)</b> - Small, focused interface</li>
 *   <li><b>Open/Closed (OCP)</b> - New scoring strategies can be added</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 */
public interface ScoreCalculator {

    /**
     * Calculates the score from an array of values.
     *
     * @param scores Array of individual scores
     * @return The calculated overall score
     */
    double calculateOverallScore(int[] scores);

    /**
     * Calculates pass/fail status.
     *
     * @param score The score achieved
     * @param total The total possible score
     * @return true if passed, false otherwise
     */
    boolean isPassed(int score, int total);

    /**
     * Calculates percentage.
     *
     * @param score The score achieved
     * @param total The total possible score
     * @return The percentage as a double
     */
    double calculatePercentage(int score, int total);
}

