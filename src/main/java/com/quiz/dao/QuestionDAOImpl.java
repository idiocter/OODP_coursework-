package com.quiz.dao;

import com.quiz.db.DatabaseConnection;
import com.quiz.model.Question;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of QuestionDAO interface for MySQL database operations.
 * <p>
 * This class provides concrete implementations for all question-related
 * database operations including CRUD operations and quiz-specific queries.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility</b> - Only handles question data persistence</li>
 *   <li><b>Open/Closed</b> - Implements QuestionDAO interface for extensibility</li>
 *   <li><b>Interface Segregation</b> - Implements focused QuestionDAO interface</li>
 *   <li><b>Dependency Inversion</b> - Depends on DatabaseConnection abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuestionDAO
 * @see Question
 */
public class QuestionDAOImpl implements QuestionDAO {

    /**
     * {@inheritDoc}
     * <p>
     * Inserts a new question with all options and links it to a quiz.
     * </p>
     */
    @Override
    public void addQuestion(Question question) {
        String sql = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_answer, difficulty, quiz_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, question.getQuestionText());
            pstmt.setString(2, question.getOptionA());
            pstmt.setString(3, question.getOptionB());
            pstmt.setString(4, question.getOptionC());
            pstmt.setString(5, question.getOptionD());
            pstmt.setString(6, question.getCorrectAnswer());
            pstmt.setString(7, question.getDifficulty());
            pstmt.setInt(8, question.getQuizId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * Updates all fields of an existing question identified by ID.
     * </p>
     */
    @Override
    public void updateQuestion(Question question) {
        String sql = "UPDATE questions SET question_text = ?, option_a = ?, option_b = ?, option_c = ?, option_d = ?, correct_answer = ?, difficulty = ?, quiz_id = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, question.getQuestionText());
            pstmt.setString(2, question.getOptionA());
            pstmt.setString(3, question.getOptionB());
            pstmt.setString(4, question.getOptionC());
            pstmt.setString(5, question.getOptionD());
            pstmt.setString(6, question.getCorrectAnswer());
            pstmt.setString(7, question.getDifficulty());
            pstmt.setInt(8, question.getQuizId());
            pstmt.setInt(9, question.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * Permanently removes a question from the database.
     * </p>
     */
    @Override
    public void deleteQuestion(int id) {
        String sql = "DELETE FROM questions WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves all questions from all quizzes for admin management.
     * </p>
     */
    @Override
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                questions.add(createQuestionFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieves questions filtered by quiz ID for quiz taking functionality.
     * </p>
     */
    @Override
    public List<Question> getQuestionsByQuizId(int quizId) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE quiz_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, quizId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    questions.add(createQuestionFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Returns count using SQL COUNT aggregate function.
     * </p>
     */
    @Override
    public int getTotalQuestionsCount() {
        String sql = "SELECT COUNT(*) FROM questions";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Helper method to create a Question object from a ResultSet row.
     * <p>
     * Extracts all question fields and constructs a Question instance.
     * </p>
     *
     * @param rs The ResultSet positioned at a valid row
     * @return A new Question object populated from the result set
     * @throws SQLException if a database access error occurs
     */
    private Question createQuestionFromResultSet(ResultSet rs) throws SQLException {
        return new Question(
                rs.getInt("id"),
                rs.getString("question_text"),
                rs.getString("option_a"),
                rs.getString("option_b"),
                rs.getString("option_c"),
                rs.getString("option_d"),
                rs.getString("correct_answer"),
                rs.getString("difficulty"),
                rs.getInt("quiz_id"));
    }
}
