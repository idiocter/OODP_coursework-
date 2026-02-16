package com.quiz.service;

import com.quiz.model.Attempt;

import java.sql.Timestamp;
import java.util.List;

/**
 * Service interface for attempt-related business operations.
 * <p>
 * This interface defines the contract for quiz attempt business logic,
 * including recording attempts, calculating statistics, and providing
 * leaderboard data.
 * </p>
 *
 * <h3>SOLID Principles:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Handles attempt business logic only</li>
 *   <li><b>Interface Segregation (ISP)</b> - Focused interface for attempt operations</li>
 *   <li><b>Dependency Inversion (DIP)</b> - High-level modules depend on this abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see AttemptServiceImpl
 */
public interface AttemptService {

    /**
     * Records a new quiz attempt.
     *
     * @param attempt The attempt to record
     */
    void recordAttempt(Attempt attempt);

    /**
     * Gets all attempts (for leaderboard).
     *
     * @return List of all attempts sorted by score
     */
    List<Attempt> getAllAttempts();

    /**
     * Gets attempts for a specific quiz.
     *
     * @param quizId The quiz ID
     * @return List of attempts for the quiz
     */
    List<Attempt> getAttemptsByQuiz(int quizId);

    /**
     * Gets attempts for a specific user.
     *
     * @param userId The user ID
     * @return List of user's attempts
     */
    List<Attempt> getAttemptsByUser(int userId);

    /**
     * Gets filtered attempts for leaderboard display.
     *
     * @param category Category filter (null or "All Categories" for all)
     * @param level Level filter (null or "All Levels" for all)
     * @return Filtered list of attempts
     */
    List<Attempt> getLeaderboardAttempts(String category, String level);

    /**
     * Gets total attempts count.
     *
     * @return Total number of attempts
     */
    int getTotalAttemptCount();

    // ==================== User Statistics ====================

    /**
     * Gets total attempts by a user.
     *
     * @param userId The user ID
     * @return Number of attempts
     */
    int getUserAttemptCount(int userId);

    /**
     * Gets user's average score.
     *
     * @param userId The user ID
     * @return Average score
     */
    double getUserAverageScore(int userId);

    /**
     * Gets user's best score.
     *
     * @param userId The user ID
     * @return Best score achieved
     */
    int getUserBestScore(int userId);

    /**
     * Gets user's last attempt date.
     *
     * @param userId The user ID
     * @return Timestamp of last attempt
     */
    Timestamp getUserLastAttemptDate(int userId);

    /**
     * Gets highest score for a difficulty level.
     *
     * @param level The difficulty level
     * @return Highest score at that level
     */
    int getHighestScoreByLevel(String level);
}

