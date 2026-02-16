package com.quiz.dao;

import com.quiz.model.Question;
import java.util.List;

/**
 * Data Access Object interface for Question entity operations.
 * <p>
 * Defines the contract for all question-related database operations including
 * CRUD operations and queries for retrieving questions by quiz.
 * </p>
 *
 * <h3>Design Pattern:</h3>
 * <p>
 * This interface follows the DAO pattern, ensuring separation of concerns
 * between data access and business logic layers.
 * </p>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuestionDAOImpl
 * @see Question
 */
public interface QuestionDAO {

    /**
     * Adds a new question to the database.
     * <p>
     * Inserts a question with all its options and associates it with a quiz.
     * </p>
     *
     * @param question The Question object to add
     */
    void addQuestion(Question question);

    /**
     * Updates an existing question in the database.
     * <p>
     * Modifies the question record with new values including text, options,
     * correct answer, and difficulty.
     * </p>
     *
     * @param question The Question object with updated values
     */
    void updateQuestion(Question question);

    /**
     * Deletes a question from the database.
     * <p>
     * Permanently removes the question record.
     * </p>
     *
     * @param id The ID of the question to delete
     */
    void deleteQuestion(int id);

    /**
     * Retrieves all questions from the database.
     * <p>
     * Returns a complete list of all questions across all quizzes.
     * </p>
     *
     * @return A List of all Question objects
     */
    List<Question> getAllQuestions();

    /**
     * Retrieves all questions belonging to a specific quiz.
     * <p>
     * Returns questions filtered by quiz ID, typically used when
     * a user starts taking a quiz.
     * </p>
     *
     * @param quizId The ID of the quiz to get questions for
     * @return A List of Question objects for the specified quiz
     */
    List<Question> getQuestionsByQuizId(int quizId);

    /**
     * Gets the total count of questions in the system.
     * <p>
     * Used for dashboard statistics and reporting.
     * </p>
     *
     * @return The total number of questions
     */
    int getTotalQuestionsCount();
}
