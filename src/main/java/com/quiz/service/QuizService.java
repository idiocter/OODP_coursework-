package com.quiz.service;

import com.quiz.model.Quiz;
import com.quiz.model.Question;

import java.util.List;

/**
 * Service interface for quiz-related business operations.
 * <p>
 * This interface defines the contract for quiz and question business logic,
 * separating it from data access concerns. It combines quiz and question
 * operations as they are closely related in business context.
 * </p>
 *
 * <h3>SOLID Principles:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Handles quiz/question business logic</li>
 *   <li><b>Interface Segregation (ISP)</b> - Focused interface for quiz operations</li>
 *   <li><b>Dependency Inversion (DIP)</b> - High-level modules depend on this abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuizServiceImpl
 */
public interface QuizService {

    // ==================== Quiz Operations ====================

    /**
     * Creates a new quiz.
     *
     * @param quiz The quiz to create
     */
    void createQuiz(Quiz quiz);

    /**
     * Updates an existing quiz.
     *
     * @param quiz The quiz with updated values
     */
    void updateQuiz(Quiz quiz);

    /**
     * Deletes a quiz by ID.
     *
     * @param quizId The ID of the quiz to delete
     */
    void deleteQuiz(int quizId);

    /**
     * Gets all quizzes.
     *
     * @return List of all quizzes
     */
    List<Quiz> getAllQuizzes();

    /**
     * Gets a quiz by ID.
     *
     * @param quizId The quiz ID
     * @return The quiz, or null if not found
     */
    Quiz getQuizById(int quizId);

    /**
     * Gets quizzes filtered by category.
     *
     * @param category The category to filter by, or null for all
     * @return Filtered list of quizzes
     */
    List<Quiz> getQuizzesByCategory(String category);

    /**
     * Gets total quiz count.
     *
     * @return Total number of quizzes
     */
    int getTotalQuizCount();

    // ==================== Question Operations ====================

    /**
     * Creates a new question.
     *
     * @param question The question to create
     */
    void createQuestion(Question question);

    /**
     * Updates an existing question.
     *
     * @param question The question with updated values
     */
    void updateQuestion(Question question);

    /**
     * Deletes a question by ID.
     *
     * @param questionId The ID of the question to delete
     */
    void deleteQuestion(int questionId);

    /**
     * Gets all questions for a specific quiz.
     *
     * @param quizId The quiz ID
     * @return List of questions for the quiz
     */
    List<Question> getQuestionsByQuizId(int quizId);

    /**
     * Gets questions filtered by category and level.
     * <p>
     * Used for creating custom assessments.
     * </p>
     *
     * @param categories List of categories to include
     * @param level The difficulty level
     * @param limit Maximum number of questions
     * @return Filtered and limited list of questions
     */
    List<Question> getQuestionsForAssessment(List<String> categories, String level, int limit);

    /**
     * Gets all questions.
     *
     * @return List of all questions
     */
    List<Question> getAllQuestions();

    /**
     * Gets total question count.
     *
     * @return Total number of questions
     */
    int getTotalQuestionCount();
}

