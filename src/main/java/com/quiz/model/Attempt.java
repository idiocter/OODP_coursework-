package com.quiz.model;

import java.sql.Timestamp;

/**
 * Represents a user's attempt at a quiz.
 * <p>
 * An attempt records the details of a user taking a quiz, including their score,
 * the time taken, and when the attempt occurred. This data is used for tracking
 * user progress, generating leaderboards, and providing performance analytics.
 * </p>
 *
 * <h3>Recorded Metrics:</h3>
 * <ul>
 *   <li>Score - Number of correct answers</li>
 *   <li>Total Marks - Total number of questions</li>
 *   <li>Time Taken - Duration in seconds</li>
 *   <li>Attempt Date - Timestamp of when the quiz was completed</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see User
 * @see Quiz
 * @see com.quiz.dao.AttemptDAO
 */
public class Attempt {

    /** Unique identifier for the attempt in the database */
    private int id;

    /** Foreign key reference to the user who made the attempt */
    private int userId;

    /** Foreign key reference to the quiz that was attempted */
    private int quizId;

    /** Number of correct answers */
    private int score;

    /** Total number of questions in the quiz */
    private int totalMarks;

    /** Time taken to complete the quiz in seconds */
    private int timeTaken;

    /** Timestamp when the attempt was completed */
    private Timestamp attemptDate;

    /** User's email/name for display in results table (joined data) */
    private String userEmail;

    /** Quiz title for display in results table (joined data) */
    private String quizTitle;

    /** Quiz category for leaderboard filtering (joined data) */
    private String quizCategory;

    /** Quiz difficulty level for leaderboard filtering (joined data) */
    private String quizLevel;

    /**
     * Constructs a new Attempt with core attempt data.
     * <p>
     * Additional display fields (userEmail, quizTitle, quizCategory, quizLevel)
     * can be set separately using setter methods after retrieval from database
     * with JOIN queries.
     * </p>
     *
     * @param id          The unique identifier for the attempt
     * @param userId      The ID of the user who made the attempt
     * @param quizId      The ID of the quiz that was attempted
     * @param score       The number of correct answers
     * @param totalMarks  The total number of questions
     * @param timeTaken   The time taken in seconds
     * @param attemptDate The timestamp of completion
     */
    public Attempt(int id, int userId, int quizId, int score, int totalMarks, int timeTaken, Timestamp attemptDate) {
        this.id = id;
        this.userId = userId;
        this.quizId = quizId;
        this.score = score;
        this.totalMarks = totalMarks;
        this.timeTaken = timeTaken;
        this.attemptDate = attemptDate;
    }

    /**
     * Gets the unique identifier of the attempt.
     *
     * @return The attempt ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the attempt.
     *
     * @param id The attempt ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the ID of the user who made the attempt.
     *
     * @return The user ID
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Sets the ID of the user who made the attempt.
     *
     * @param userId The user ID to set
     */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /**
     * Gets the ID of the quiz that was attempted.
     *
     * @return The quiz ID
     */
    public int getQuizId() {
        return quizId;
    }

    /**
     * Sets the ID of the quiz that was attempted.
     *
     * @param quizId The quiz ID to set
     */
    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    /**
     * Gets the score (number of correct answers).
     *
     * @return The score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score.
     *
     * @param score The score to set
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Gets the total number of questions.
     *
     * @return The total marks
     */
    public int getTotalMarks() {
        return totalMarks;
    }

    /**
     * Sets the total number of questions.
     *
     * @param totalMarks The total marks to set
     */
    public void setTotalMarks(int totalMarks) {
        this.totalMarks = totalMarks;
    }

    /**
     * Gets the time taken to complete the quiz.
     *
     * @return The time taken in seconds
     */
    public int getTimeTaken() {
        return timeTaken;
    }

    /**
     * Sets the time taken to complete the quiz.
     *
     * @param timeTaken The time taken in seconds
     */
    public void setTimeTaken(int timeTaken) {
        this.timeTaken = timeTaken;
    }

    /**
     * Gets the timestamp of when the attempt was completed.
     *
     * @return The attempt date
     */
    public Timestamp getAttemptDate() {
        return attemptDate;
    }

    /**
     * Sets the timestamp of when the attempt was completed.
     *
     * @param attemptDate The attempt date to set
     */
    public void setAttemptDate(Timestamp attemptDate) {
        this.attemptDate = attemptDate;
    }

    /**
     * Gets the user's email/name for display purposes.
     * <p>
     * This is populated from JOIN queries for convenience in results display.
     * </p>
     *
     * @return The user email/name
     */
    public String getUserEmail() {
        return userEmail;
    }

    /**
     * Sets the user's email/name for display purposes.
     *
     * @param userEmail The user email/name to set
     */
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    /**
     * Gets the quiz title for display purposes.
     *
     * @return The quiz title
     */
    public String getQuizTitle() {
        return quizTitle;
    }

    /**
     * Sets the quiz title for display purposes.
     *
     * @param quizTitle The quiz title to set
     */
    public void setQuizTitle(String quizTitle) {
        this.quizTitle = quizTitle;
    }

    /**
     * Gets the quiz category for leaderboard filtering.
     *
     * @return The quiz category
     */
    public String getQuizCategory() {
        return quizCategory;
    }

    /**
     * Sets the quiz category for leaderboard filtering.
     *
     * @param quizCategory The quiz category to set
     */
    public void setQuizCategory(String quizCategory) {
        this.quizCategory = quizCategory;
    }

    /**
     * Gets the quiz difficulty level for leaderboard filtering.
     *
     * @return The quiz level
     */
    public String getQuizLevel() {
        return quizLevel;
    }

    /**
     * Sets the quiz difficulty level for leaderboard filtering.
     *
     * @param quizLevel The quiz level to set
     */
    public void setQuizLevel(String quizLevel) {
        this.quizLevel = quizLevel;
    }
}
