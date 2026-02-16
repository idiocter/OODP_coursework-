package com.quiz.service;

import com.quiz.dao.AttemptDAO;
import com.quiz.model.Attempt;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of AttemptService interface.
 * <p>
 * This class implements attempt-related business logic, including
 * recording attempts, calculating statistics, and filtering for
 * leaderboard display.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Handles attempt business logic only</li>
 *   <li><b>Open/Closed (OCP)</b> - Implements interface for extensibility</li>
 *   <li><b>Liskov Substitution (LSP)</b> - Can substitute AttemptService interface</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Depends on AttemptDAO abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see AttemptService
 * @see AttemptDAO
 */
public class AttemptServiceImpl implements AttemptService {

    /** The AttemptDAO for data access */
    private final AttemptDAO attemptDAO;

    /**
     * Constructs an AttemptServiceImpl with the specified DAO.
     *
     * @param attemptDAO The AttemptDAO implementation
     */
    public AttemptServiceImpl(AttemptDAO attemptDAO) {
        this.attemptDAO = attemptDAO;
    }

    /**
     * Default constructor using DAOFactory.
     */
    public AttemptServiceImpl() {
        this(DAOFactory.getAttemptDAO());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void recordAttempt(Attempt attempt) {
        if (attempt != null && attempt.getUserId() > 0) {
            attemptDAO.addAttempt(attempt);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Attempt> getAllAttempts() {
        return attemptDAO.getAllAttempts();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Attempt> getAttemptsByQuiz(int quizId) {
        if (quizId <= 0) {
            return List.of();
        }
        return attemptDAO.getAttemptsByQuizId(quizId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Attempt> getAttemptsByUser(int userId) {
        if (userId <= 0) {
            return List.of();
        }
        return attemptDAO.getAttemptsByUserId(userId);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Implements filtering logic for leaderboard:
     * <ul>
     *   <li>Filters by category if specified</li>
     *   <li>Filters by level if specified (Expert maps to Advanced)</li>
     * </ul>
     * </p>
     */
    @Override
    public List<Attempt> getLeaderboardAttempts(String category, String level) {
        List<Attempt> allAttempts = attemptDAO.getAllAttempts();

        return allAttempts.stream()
                .filter(a -> {
                    // Category filter
                    boolean categoryMatch = category == null ||
                            category.equals("All Categories") ||
                            (a.getQuizCategory() != null && a.getQuizCategory().contains(category));

                    // Level filter
                    boolean levelMatch = level == null ||
                            level.equals("All Levels") ||
                            (a.getQuizLevel() != null && a.getQuizLevel().equalsIgnoreCase(level)) ||
                            (level.equals("Expert") && a.getQuizLevel() != null &&
                             a.getQuizLevel().equalsIgnoreCase("Advanced"));

                    return categoryMatch && levelMatch;
                })
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTotalAttemptCount() {
        return attemptDAO.getTotalAttemptsCount();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getUserAttemptCount(int userId) {
        if (userId <= 0) {
            return 0;
        }
        return attemptDAO.getTotalAttemptsCountByUserId(userId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getUserAverageScore(int userId) {
        if (userId <= 0) {
            return 0.0;
        }
        return attemptDAO.getAverageScoreByUserId(userId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getUserBestScore(int userId) {
        if (userId <= 0) {
            return 0;
        }
        return attemptDAO.getBestScoreByUserId(userId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Timestamp getUserLastAttemptDate(int userId) {
        if (userId <= 0) {
            return null;
        }
        return attemptDAO.getLastAttemptDateByUserId(userId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getHighestScoreByLevel(String level) {
        if (level == null || level.isEmpty()) {
            return 0;
        }
        return attemptDAO.getHighestScoreByLevel(level);
    }
}

