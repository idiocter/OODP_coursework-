package com.quiz.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages a collection of Competitor objects and provides statistical analysis.
 * <p>
 * The CompetitorList class serves as a repository for competitors and provides
 * various methods for querying and analyzing competitor data. It supports
 * operations such as finding the highest scorer, calculating score frequencies,
 * and generating comprehensive statistical reports.
 * </p>
 *
 * <h3>Key Features:</h3>
 * <ul>
 *   <li>Add and retrieve competitors</li>
 *   <li>Find highest scoring competitor overall or by level</li>
 *   <li>Calculate score frequency distribution</li>
 *   <li>Generate formatted statistical reports</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see Competitor
 * @see com.quiz.manager.Manager
 */
public class CompetitorList {

    /** Internal list storing all competitors */
    private List<Competitor> competitors;

    /**
     * Constructs an empty CompetitorList.
     * <p>
     * Initializes an empty ArrayList to store competitors.
     * </p>
     */
    public CompetitorList() {
        this.competitors = new ArrayList<>();
    }

    /**
     * Adds a competitor to the list.
     * 
     * @param c The Competitor to add
     */
    public void addCompetitor(Competitor c) {
        competitors.add(c);
    }

    /**
     * Returns the list of all competitors.
     * 
     * @return A List of all Competitor objects
     */
    public List<Competitor> getCompetitors() {
        return competitors;
    }

    /**
     * Returns the total count of competitors in the list.
     * 
     * @return The number of competitors
     */
    public int getTotalCompetitors() {
        return competitors.size();
    }

    /**
     * Finds the highest overall score achieved by competitors at a specific level.
     * <p>
     * Filters competitors by the given level and returns the maximum overall score.
     * </p>
     *
     * @param level The skill level to filter by (case-insensitive)
     * @return The highest overall score, or 0 if no competitors match
     */
    public double getHighestProgress(String level) {
        double highest = 0;
        for (Competitor c : competitors) {
            if (c.getLevel().equalsIgnoreCase(level) && c.getOverallScore() > highest) {
                highest = c.getOverallScore();
            }
        }
        return highest;
    }

    /**
     * Finds and returns the competitor with the highest overall score.
     * <p>
     * Iterates through all competitors to find the one with the maximum
     * overall score as calculated by {@link Competitor#getOverallScore()}.
     * </p>
     *
     * @return The highest scoring Competitor, or null if the list is empty
     */
    public Competitor getHighestScorer() {
        if (competitors.isEmpty())
            return null;

        Competitor highest = competitors.get(0);
        for (Competitor c : competitors) {
            if (c.getOverallScore() > highest.getOverallScore()) {
                highest = c;
            }
        }
        return highest;
    }

    /**
     * Calculates the frequency distribution of individual scores.
     * <p>
     * Iterates through all competitors' score arrays and counts
     * how many times each score value appears across all attempts.
     * </p>
     *
     * @return A Map where keys are score values and values are their frequencies
     */
    public Map<Integer, Integer> getScoreFrequencies() {
        Map<Integer, Integer> freq = new HashMap<>();
        for (Competitor c : competitors) {
            for (int score : c.getScoreArray()) {
                freq.put(score, freq.getOrDefault(score, 0) + 1);
            }
        }
        return freq;
    }

    /**
     * Generates a comprehensive statistical summary report.
     * <p>
     * Creates a formatted string containing:
     * <ul>
     *   <li>Total number of competitors</li>
     *   <li>Highest scoring competitor's name and score</li>
     *   <li>Frequency distribution of all individual scores</li>
     * </ul>
     * </p>
     *
     * @return A formatted string containing the statistical summary
     */
    public String getStatisticsReport() {
        Competitor top = getHighestScorer();
        StringBuilder sb = new StringBuilder();

        // Header
        sb.append("Statistical Summary:\n");

        // Total competitors
        sb.append("• Total number of competitors: ").append(getTotalCompetitors()).append("\n");

        // Highest scorer information
        if (top != null) {
            sb.append("• Competitor with the highest score: ")
                    .append(top.getName().getFullName())
                    .append(" with an overall score of ")
                    .append(String.format("%.1f", top.getOverallScore()))
                    .append("\n");
        }

        // Score frequency distribution
        sb.append("• Frequency of individual scores:\n");
        Map<Integer, Integer> freq = getScoreFrequencies();

        if (!freq.isEmpty()) {
            // Find range of scores for display
            int minScore = freq.keySet().stream().min(Integer::compare).get();
            int maxScore = freq.keySet().stream().max(Integer::compare).get();

            // Print score values header row
            sb.append("Score: ");
            for (int i = minScore; i <= maxScore; i++)
                sb.append(i).append(" ");

            // Print frequency values row
            sb.append("\nFrequency: ");
            for (int i = minScore; i <= maxScore; i++)
                sb.append(freq.getOrDefault(i, 0)).append(" ");
        } else {
            sb.append("No scores available.");
        }

        return sb.toString();
    }
}
