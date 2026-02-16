package com.quiz.service;

import com.quiz.dao.QuizDAO;
import com.quiz.dao.QuestionDAO;
import com.quiz.model.Quiz;
import com.quiz.model.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of QuizService interface.
 * <p>
 * This class implements quiz and question business logic, delegating
 * data access to the injected DAOs. It demonstrates proper layered
 * architecture with clear separation of concerns.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Handles quiz/question business logic only</li>
 *   <li><b>Open/Closed (OCP)</b> - Implements interface for extensibility</li>
 *   <li><b>Liskov Substitution (LSP)</b> - Can substitute QuizService interface</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Depends on DAO abstractions</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuizService
 * @see QuizDAO
 * @see QuestionDAO
 */
public class QuizServiceImpl implements QuizService {

    /** The QuizDAO for quiz data access */
    private final QuizDAO quizDAO;

    /** The QuestionDAO for question data access */
    private final QuestionDAO questionDAO;

    /**
     * Constructs a QuizServiceImpl with the specified DAOs.
     * <p>
     * Follows Dependency Injection pattern.
     * </p>
     *
     * @param quizDAO The QuizDAO implementation
     * @param questionDAO The QuestionDAO implementation
     */
    public QuizServiceImpl(QuizDAO quizDAO, QuestionDAO questionDAO) {
        this.quizDAO = quizDAO;
        this.questionDAO = questionDAO;
    }

    /**
     * Default constructor using DAOFactory.
     */
    public QuizServiceImpl() {
        this(DAOFactory.getQuizDAO(), DAOFactory.getQuestionDAO());
    }

    // ==================== Quiz Operations ====================

    /**
     * {@inheritDoc}
     */
    @Override
    public void createQuiz(Quiz quiz) {
        if (quiz != null && quiz.getTitle() != null && !quiz.getTitle().trim().isEmpty()) {
            quizDAO.addQuiz(quiz);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateQuiz(Quiz quiz) {
        if (quiz != null && quiz.getId() > 0) {
            quizDAO.updateQuiz(quiz);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteQuiz(int quizId) {
        if (quizId > 0) {
            quizDAO.deleteQuiz(quizId);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Quiz> getAllQuizzes() {
        return quizDAO.getAllQuizzes();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Quiz getQuizById(int quizId) {
        if (quizId <= 0) {
            return null;
        }
        return quizDAO.getQuizById(quizId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Quiz> getQuizzesByCategory(String category) {
        List<Quiz> allQuizzes = quizDAO.getAllQuizzes();

        if (category == null || category.equals("All Categories")) {
            return allQuizzes;
        }

        return allQuizzes.stream()
                .filter(q -> q.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTotalQuizCount() {
        return quizDAO.getTotalQuizzesCount();
    }

    // ==================== Question Operations ====================

    /**
     * {@inheritDoc}
     */
    @Override
    public void createQuestion(Question question) {
        if (question != null && question.getQuestionText() != null) {
            questionDAO.addQuestion(question);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateQuestion(Question question) {
        if (question != null && question.getId() > 0) {
            questionDAO.updateQuestion(question);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteQuestion(int questionId) {
        if (questionId > 0) {
            questionDAO.deleteQuestion(questionId);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Question> getQuestionsByQuizId(int quizId) {
        if (quizId <= 0) {
            return new ArrayList<>();
        }
        return questionDAO.getQuestionsByQuizId(quizId);
    }

    /**
     * {@inheritDoc}
     * <p>
     * This method implements the business logic for creating custom assessments:
     * <ol>
     *   <li>Filters quizzes by selected categories</li>
     *   <li>Filters by difficulty level</li>
     *   <li>Collects all matching questions</li>
     *   <li>Shuffles and limits to requested count</li>
     * </ol>
     * </p>
     */
    @Override
    public List<Question> getQuestionsForAssessment(List<String> categories, String level, int limit) {
        List<Question> matchingQuestions = new ArrayList<>();
        List<Quiz> quizzes = quizDAO.getAllQuizzes();

        for (Quiz quiz : quizzes) {
            // Check category match
            boolean categoryMatch = categories.stream()
                    .anyMatch(c -> c.equalsIgnoreCase(quiz.getCategory()));

            // Check level match (Expert maps to Advanced)
            boolean levelMatch = quiz.getLevel().equalsIgnoreCase(level) ||
                    (level.equals("Expert") && quiz.getLevel().equalsIgnoreCase("Advanced"));

            if (categoryMatch && levelMatch) {
                matchingQuestions.addAll(questionDAO.getQuestionsByQuizId(quiz.getId()));
            }
        }

        // Shuffle for randomization
        Collections.shuffle(matchingQuestions);

        // Limit to requested count
        int actualLimit = Math.min(limit, matchingQuestions.size());
        return matchingQuestions.subList(0, actualLimit);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Question> getAllQuestions() {
        return questionDAO.getAllQuestions();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTotalQuestionCount() {
        return questionDAO.getTotalQuestionsCount();
    }
}

