package com.quiz.service;

import com.quiz.dao.*;

/**
 * Factory class for creating DAO instances.
 * <p>
 * This class implements the Factory Design Pattern and supports the
 * Dependency Inversion Principle (DIP) by centralizing DAO creation.
 * High-level modules depend on this factory rather than concrete DAO
 * implementations directly.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Only responsible for creating DAO instances</li>
 *   <li><b>Open/Closed (OCP)</b> - Can add new DAO types without modifying existing code</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Provides abstraction for DAO creation</li>
 * </ul>
 *
 * <h3>Usage Example:</h3>
 * <pre>
 * // Get DAO instances through factory
 * UserDAO userDAO = DAOFactory.getUserDAO();
 * QuizDAO quizDAO = DAOFactory.getQuizDAO();
 * </pre>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @since 2024
 */
public class DAOFactory {

    // Singleton instances for DAOs (lazy initialization)
    private static UserDAO userDAO;
    private static QuizDAO quizDAO;
    private static QuestionDAO questionDAO;
    private static AttemptDAO attemptDAO;

    /**
     * Private constructor to prevent instantiation.
     * This class provides only static factory methods.
     */
    private DAOFactory() {
        // Prevent instantiation
    }

    /**
     * Gets or creates a UserDAO instance.
     * <p>
     * Uses lazy initialization to create the DAO only when first needed.
     * Returns the same instance on subsequent calls (Singleton pattern).
     * </p>
     *
     * @return The UserDAO implementation instance
     */
    public static synchronized UserDAO getUserDAO() {
        if (userDAO == null) {
            userDAO = new UserDAOImpl();
        }
        return userDAO;
    }

    /**
     * Gets or creates a QuizDAO instance.
     *
     * @return The QuizDAO implementation instance
     */
    public static synchronized QuizDAO getQuizDAO() {
        if (quizDAO == null) {
            quizDAO = new QuizDAOImpl();
        }
        return quizDAO;
    }

    /**
     * Gets or creates a QuestionDAO instance.
     *
     * @return The QuestionDAO implementation instance
     */
    public static synchronized QuestionDAO getQuestionDAO() {
        if (questionDAO == null) {
            questionDAO = new QuestionDAOImpl();
        }
        return questionDAO;
    }

    /**
     * Gets or creates an AttemptDAO instance.
     *
     * @return The AttemptDAO implementation instance
     */
    public static synchronized AttemptDAO getAttemptDAO() {
        if (attemptDAO == null) {
            attemptDAO = new AttemptDAOImpl();
        }
        return attemptDAO;
    }

    /**
     * Resets all DAO instances.
     * <p>
     * Useful for testing purposes to ensure fresh instances.
     * </p>
     */
    public static synchronized void resetAll() {
        userDAO = null;
        quizDAO = null;
        questionDAO = null;
        attemptDAO = null;
    }

    /**
     * Sets a custom UserDAO implementation.
     * <p>
     * Allows injection of mock or alternative implementations
     * for testing or different database backends.
     * </p>
     *
     * @param dao The UserDAO implementation to use
     */
    public static synchronized void setUserDAO(UserDAO dao) {
        userDAO = dao;
    }

    /**
     * Sets a custom QuizDAO implementation.
     *
     * @param dao The QuizDAO implementation to use
     */
    public static synchronized void setQuizDAO(QuizDAO dao) {
        quizDAO = dao;
    }

    /**
     * Sets a custom QuestionDAO implementation.
     *
     * @param dao The QuestionDAO implementation to use
     */
    public static synchronized void setQuestionDAO(QuestionDAO dao) {
        questionDAO = dao;
    }

    /**
     * Sets a custom AttemptDAO implementation.
     *
     * @param dao The AttemptDAO implementation to use
     */
    public static synchronized void setAttemptDAO(AttemptDAO dao) {
        attemptDAO = dao;
    }
}

