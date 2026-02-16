package com.quiz.dao;

import com.quiz.db.DatabaseConnection;
import com.quiz.model.Attempt;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of AttemptDAO interface for MySQL database operations.
 * <p>
 * This class provides concrete implementations for all attempt-related
 * database operations including recording attempts, retrieving statistics,
 * and synchronizing with the competitors table for competition reports.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility</b> - Only handles attempt data persistence</li>
 *   <li><b>Open/Closed</b> - Implements AttemptDAO interface for extensibility</li>
 *   <li><b>Interface Segregation</b> - Implements focused AttemptDAO interface</li>
 *   <li><b>Dependency Inversion</b> - Depends on DatabaseConnection abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see AttemptDAO
 * @see Attempt
 */
public class AttemptDAOImpl implements AttemptDAO {

    /**
     * {@inheritDoc}
     * <p>
     * Records a new attempt and synchronizes with the competitors table
     * for the competition report feature.
     * </p>
     */
    @Override
    public void addAttempt(Attempt attempt) {
        String sql = "INSERT INTO attempts (user_id, quiz_id, score, total_marks, time_taken, quiz_category, quiz_level) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, attempt.getUserId());
            pstmt.setInt(2, attempt.getQuizId());
            pstmt.setInt(3, attempt.getScore());
            pstmt.setInt(4, attempt.getTotalMarks());
            pstmt.setInt(5, attempt.getTimeTaken());
            pstmt.setString(6, attempt.getQuizCategory());
            pstmt.setString(7, attempt.getQuizLevel());
            pstmt.executeUpdate();

            // Sync with competitors table for competition report
            syncWithCompetitors(attempt.getUserId(), attempt.getQuizId(), attempt.getScore(), conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Synchronizes attempt data with the competitors table.
     * <p>
     * This method maintains the competitors table used for competition reports.
     * It stores up to 5 scores per user, rotating through score slots (score1-score5).
     * </p>
     *
     * @param userId The ID of the user who made the attempt
     * @param quizId The ID of the quiz that was attempted
     * @param score  The score achieved
     * @param conn   The database connection to use (for transaction consistency)
     */
    private void syncWithCompetitors(int userId, int quizId, int score, Connection conn) {
        try {
            // Step 1: Get User and Quiz information for the competitors record
            String infoSql = "SELECT u.first_name, u.last_name, q.level FROM users u, quizzes q WHERE u.id = ? AND q.id = ?";
            String firstName = "", lastName = "", level = "Beginner";
            try (PreparedStatement ps = conn.prepareStatement(infoSql)) {
                ps.setInt(1, userId);
                ps.setInt(2, quizId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        firstName = rs.getString("first_name");
                        lastName = rs.getString("last_name");
                        level = rs.getString("level");
                    }
                }
            }

            // Step 2: Count existing attempts to determine score slot (1-5, rotating)
            String countSql = "SELECT COUNT(*) FROM attempts WHERE user_id = ?";
            int attemptCount = 0;
            try (PreparedStatement ps = conn.prepareStatement(countSql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next())
                        attemptCount = rs.getInt(1);
                }
            }

            // Calculate which score column to update (score1 through score5)
            int slot = ((attemptCount - 1) % 5) + 1;
            String scoreCol = "score" + slot;

            // Step 3: Check if competitor record already exists
            String checkSql = "SELECT id FROM competitors WHERE id = ?";
            boolean exists = false;
            try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    exists = rs.next();
                }
            }

            // Step 4: Update existing record or insert new one
            if (exists) {
                // Update the appropriate score column
                String updateSql = "UPDATE competitors SET " + scoreCol + " = ?, level = ? WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setInt(1, score);
                    ps.setString(2, level);
                    ps.setInt(3, userId);
                    ps.executeUpdate();
                }
            } else {
                // Insert new competitor record
                String insertSql = "INSERT INTO competitors (id, first_name, last_name, level, country, " + scoreCol
                        + ") VALUES (?, ?, ?, ?, 'Global', ?)";
                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                    ps.setInt(1, userId);
                    ps.setString(2, firstName);
                    ps.setString(3, lastName);
                    ps.setString(4, level);
                    ps.setInt(5, score);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to sync with competitors: " + e.getMessage());
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * Returns attempts sorted by score (descending) and time (ascending)
     * for leaderboard display. Includes user name via JOIN.
     * </p>
     */
    @Override
    public List<Attempt> getAllAttempts() {
        List<Attempt> attempts = new ArrayList<>();
        String sql = "SELECT a.*, u.first_name, u.last_name FROM attempts a " +
                "JOIN users u ON a.user_id = u.id ORDER BY a.score DESC, a.time_taken ASC";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Attempt attempt = createAttemptFromResultSet(rs);
                // Set joined user name data
                attempt.setUserEmail(rs.getString("first_name") + " " + rs.getString("last_name"));
                attempt.setQuizCategory(rs.getString("quiz_category"));
                attempt.setQuizLevel(rs.getString("quiz_level"));
                attempts.add(attempt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return attempts;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Returns attempts for a specific quiz with user and quiz details.
     * </p>
     */
    @Override
    public List<Attempt> getAttemptsByQuizId(int quizId) {
        List<Attempt> attempts = new ArrayList<>();
        String sql = "SELECT a.*, u.email as user_email, q.title as quiz_title FROM attempts a " +
                "JOIN users u ON a.user_id = u.id " +
                "JOIN quizzes q ON a.quiz_id = q.id " +
                "WHERE a.quiz_id = ? ORDER BY a.attempt_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, quizId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Attempt attempt = createAttemptFromResultSet(rs);
                    attempt.setUserEmail(rs.getString("user_email"));
                    attempt.setQuizTitle(rs.getString("quiz_title"));
                    attempts.add(attempt);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return attempts;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTotalAttemptsCount() {
        String sql = "SELECT COUNT(*) FROM attempts";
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
     * {@inheritDoc}
     * <p>
     * Returns user's attempt history with quiz titles for display.
     * </p>
     */
    @Override
    public List<Attempt> getAttemptsByUserId(int userId) {
        List<Attempt> attempts = new ArrayList<>();
        String sql = "SELECT a.*, q.title as quiz_title FROM attempts a " +
                "JOIN quizzes q ON a.quiz_id = q.id " +
                "WHERE a.user_id = ? ORDER BY a.attempt_date DESC";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Attempt attempt = createAttemptFromResultSet(rs);
                    attempt.setQuizTitle(rs.getString("quiz_title"));
                    attempts.add(attempt);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return attempts;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTotalAttemptsCountByUserId(int userId) {
        String sql = "SELECT COUNT(*) FROM attempts WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next())
                    return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Uses SQL AVG aggregate function for calculation.
     * </p>
     */
    @Override
    public double getAverageScoreByUserId(int userId) {
        String sql = "SELECT AVG(score) FROM attempts WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next())
                    return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Uses SQL MAX aggregate function for calculation.
     * </p>
     */
    @Override
    public int getBestScoreByUserId(int userId) {
        String sql = "SELECT MAX(score) FROM attempts WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next())
                    return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Timestamp getLastAttemptDateByUserId(int userId) {
        String sql = "SELECT MAX(attempt_date) FROM attempts WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next())
                    return rs.getTimestamp(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Joins with quizzes table to filter by difficulty level.
     * </p>
     */
    @Override
    public int getHighestScoreByLevel(String level) {
        String sql = "SELECT MAX(a.score) FROM attempts a JOIN quizzes q ON a.quiz_id = q.id WHERE q.level = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, level);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next())
                    return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Helper method to create an Attempt object from a ResultSet row.
     * <p>
     * Extracts core attempt fields and constructs an Attempt instance.
     * Additional fields (userEmail, quizTitle, etc.) should be set separately.
     * </p>
     *
     * @param rs The ResultSet positioned at a valid row
     * @return A new Attempt object populated from the result set
     * @throws SQLException if a database access error occurs
     */
    private Attempt createAttemptFromResultSet(ResultSet rs) throws SQLException {
        return new Attempt(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getInt("quiz_id"),
                rs.getInt("score"),
                rs.getInt("total_marks"),
                rs.getInt("time_taken"),
                rs.getTimestamp("attempt_date"));
    }
}
