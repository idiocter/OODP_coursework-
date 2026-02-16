package com.quiz.dao;

import com.quiz.model.Attempt;
import java.sql.Timestamp;
import java.util.List;

/**
 * Data Access Object interface for Attempt entity operations.
 * <p>
 * Defines the contract for all attempt-related database operations including
 * recording quiz attempts and retrieving statistics for analytics and
 * leaderboard features.
 * </p>
 *
 * <h3>Key Operations:</h3>
 * <ul>
 *   <li>Recording new quiz attempts</li>
 *   <li>Retrieving attempts by user or quiz</li>
 *   <li>Calculating user statistics (average, best score, etc.)</li>
 *   <li>Fetching leaderboard data</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see AttemptDAOImpl
 * @see Attempt
 */
public interface AttemptDAO {

    /**
     * Records a new quiz attempt in the database.
     * <p>
     * Stores the attempt details and also synchronizes the data with
     * the competitors table for the competition report feature.
     * </p>
     *
     * @param attempt The Attempt object containing attempt details
     */
    void addAttempt(Attempt attempt);

    /**
     * Retrieves all attempts from the database.
     * <p>
     * Returns attempts ordered by score (descending) and time (ascending)
     * for leaderboard display.
     * </p>
     *
     * @return A List of all Attempt objects with user and quiz details
     */
    List<Attempt> getAllAttempts();

    /**
     * Retrieves all attempts for a specific quiz.
     * <p>
     * Returns attempts filtered by quiz ID, ordered by date descending.
     * </p>
     *
     * @param quizId The ID of the quiz
     * @return A List of Attempt objects for the specified quiz
     */
    List<Attempt> getAttemptsByQuizId(int quizId);

    /**
     * Gets the total count of all attempts in the system.
     * <p>
     * Used for dashboard statistics.
     * </p>
     *
     * @return The total number of attempts
     */
    int getTotalAttemptsCount();

    /**
     * Retrieves all attempts made by a specific user.
     * <p>
     * Returns the user's attempt history, ordered by date descending.
     * </p>
     *
     * @param userId The ID of the user
     * @return A List of Attempt objects for the specified user
     */
    List<Attempt> getAttemptsByUserId(int userId);

    /**
     * Gets the total count of attempts made by a specific user.
     * <p>
     * Used for user dashboard statistics.
     * </p>
     *
     * @param userId The ID of the user
     * @return The number of attempts by the user
     */
    int getTotalAttemptsCountByUserId(int userId);

    /**
     * Calculates the average score for a specific user.
     * <p>
     * Computes the mean of all scores across the user's attempts.
     * </p>
     *
     * @param userId The ID of the user
     * @return The average score as a double
     */
    double getAverageScoreByUserId(int userId);

    /**
     * Gets the best (highest) score achieved by a specific user.
     * <p>
     * Returns the maximum score from all user's attempts.
     * </p>
     *
     * @param userId The ID of the user
     * @return The highest score achieved
     */
    int getBestScoreByUserId(int userId);

    /**
     * Gets the date of the user's most recent attempt.
     * <p>
     * Used to display when the user last took a quiz.
     * </p>
     *
     * @param userId The ID of the user
     * @return The timestamp of the last attempt, or null if no attempts
     */
    Timestamp getLastAttemptDateByUserId(int userId);

    /**
     * Gets the highest score achieved across all attempts at a specific level.
     * <p>
     * Used for admin dashboard statistics showing top scores per difficulty.
     * </p>
     *
     * @param level The difficulty level (Beginner, Intermediate, Advanced)
     * @return The highest score at that level
     */
    int getHighestScoreByLevel(String level);
}
