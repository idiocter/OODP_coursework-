package com.quiz.dao;

import com.quiz.model.Quiz;
import java.util.List;

/**
 * Data Access Object interface for Quiz entity operations.
 * <p>
 * Defines the contract for all quiz-related database operations including
 * CRUD (Create, Read, Update, Delete) operations and statistics queries.
 * </p>
 *
 * <h3>Design Pattern:</h3>
 * <p>
 * This interface follows the DAO pattern, separating data access logic
 * from business logic for better maintainability and testability.
 * </p>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuizDAOImpl
 * @see Quiz
 */
public interface QuizDAO {

    /**
     * Adds a new quiz to the database.
     * <p>
     * Inserts a quiz record with title, category, level, and status.
     * </p>
     *
     * @param quiz The Quiz object to add
     */
    void addQuiz(Quiz quiz);

    /**
     * Updates an existing quiz in the database.
     * <p>
     * Modifies the quiz record matching the ID with new values.
     * </p>
     *
     * @param quiz The Quiz object with updated values
     */
    void updateQuiz(Quiz quiz);

    /**
     * Deletes a quiz from the database.
     * <p>
     * Removes the quiz and associated questions (cascading delete).
     * </p>
     *
     * @param id The ID of the quiz to delete
     */
    void deleteQuiz(int id);

    /**
     * Retrieves all quizzes from the database.
     * <p>
     * Returns a complete list of all quizzes regardless of status.
     * </p>
     *
     * @return A List of all Quiz objects
     */
    List<Quiz> getAllQuizzes();

    /**
     * Retrieves a specific quiz by its ID.
     * <p>
     * Returns detailed quiz information for display or editing.
     * </p>
     *
     * @param id The ID of the quiz to retrieve
     * @return The Quiz object, or null if not found
     */
    Quiz getQuizById(int id);

    /**
     * Gets the total count of quizzes in the system.
     * <p>
     * Used for dashboard statistics and reporting.
     * </p>
     *
     * @return The total number of quizzes
     */
    int getTotalQuizzesCount();
}
