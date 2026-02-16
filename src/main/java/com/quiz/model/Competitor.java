package com.quiz.model;

/**
 * Represents a competitor in the quiz competition system.
 * <p>
 * The Competitor class is a core model that tracks participants in the
 * competition, maintaining their personal information, skill level, and
 * an array of scores from their quiz attempts. This class is used for
 * generating competition reports and statistical analysis.
 * </p>
 *
 * <h3>Score Tracking:</h3>
 * <p>
 * Each competitor can have up to 5 scores stored. The overall score is
 * calculated by averaging the middle three scores (excluding the highest
 * and lowest), providing a more balanced assessment of performance.
 * </p>
 *
 * <h3>Skill Levels:</h3>
 * <ul>
 *   <li>Beginner - New participants</li>
 *   <li>Intermediate - Participants with some experience</li>
 *   <li>Expert/Advanced - Experienced participants</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see Name
 * @see CompetitorList
 */
public class Competitor {

    /** Unique identifier for the competitor (linked to user ID) */
    private final int competitorID;

    /** The competitor's name (structured as Name object) */
    private final Name name;

    /** Skill level: Beginner, Intermediate, or Advanced/Expert */
    private final String level;

    /** Country of origin (additional attribute for international competitions) */
    private final String country;

    /** Array of scores from quiz attempts (up to 5 scores) */
    private final int[] scores;

    /**
     * Constructs a new Competitor with all required attributes.
     * <p>
     * If the scores array is null, an empty array of 5 elements is initialized.
     * </p>
     *
     * @param competitorID The unique identifier for the competitor
     * @param name         The competitor's Name object
     * @param level        The skill level (Beginner, Intermediate, Advanced)
     * @param country      The competitor's country
     * @param scores       Array of scores (up to 5 elements)
     */
    public Competitor(int competitorID, Name name, String level, String country, int[] scores) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
        this.scores = scores != null ? scores : new int[5];
    }

    /**
     * Gets the unique competitor ID.
     *
     * @return The competitor ID
     */
    public int getCompetitorID() {
        return competitorID;
    }

    /**
     * Gets the competitor's Name object.
     *
     * @return The Name object containing first, middle, and last names
     */
    public Name getName() {
        return name;
    }

    /**
     * Gets the competitor's skill level.
     *
     * @return The level (Beginner, Intermediate, or Advanced)
     */
    public String getLevel() {
        return level;
    }

    /**
     * Gets the array of scores.
     *
     * @return The scores array
     */
    public int[] getScoreArray() {
        return scores;
    }

    /**
     * Calculates the overall score using a trimmed mean.
     * <p>
     * The overall score is calculated by:
     * <ol>
     *   <li>Finding the minimum and maximum scores</li>
     *   <li>Subtracting both from the total sum</li>
     *   <li>Dividing by (count - 2) to get the average of middle values</li>
     * </ol>
     * This method provides a more representative score by excluding outliers.
     * </p>
     *
     * @return The calculated overall score, or 0.0 if less than 3 scores exist
     */
    public double getOverallScore() {
        // Need at least 3 scores to calculate trimmed mean
        if (scores == null || scores.length < 3)
            return 0.0;

        int sum = 0;
        int min = scores[0];
        int max = scores[0];

        // Find sum, min, and max in single pass
        for (int s : scores) {
            sum += s;
            if (s < min)
                min = s;
            if (s > max)
                max = s;
        }

        // Calculate average excluding min and max
        return (double) (sum - min - max) / (scores.length - 2);
    }

    /**
     * Gets a detailed description of the competitor.
     * <p>
     * Returns a multi-line string with full competitor information
     * including ID, name, country, level, and overall score.
     * </p>
     *
     * @return Formatted full details string
     */
    public String getFullDetails() {
        return "Competitor number " + competitorID + ", name " + name.getFullName() + ", country " + country + ".\n" +
                name.getFirstName() + " is a " + level + " and has an overall score of "
                + String.format("%.1f", getOverallScore()) + ".";
    }

    /**
     * Gets a short summary of the competitor.
     * <p>
     * Returns a condensed single-line representation using initials
     * and overall score, suitable for quick displays.
     * </p>
     *
     * @return Formatted short details string (e.g., "CN 1 (JD) has overall score 4.5.")
     */
    public String getShortDetails() {
        return "CN " + competitorID + " (" + name.getInitials() + ") has overall score "
                + String.format("%.1f", getOverallScore()) + ".";
    }
}
