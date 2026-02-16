package com.quiz.model;

/**
 * Represents a quiz in the Quiz Application system.
 * <p>
 * A quiz is a collection of questions organized by category and difficulty level.
 * Quizzes can be activated or deactivated by administrators to control their
 * availability to users.
 * </p>
 *
 * <h3>Quiz Levels:</h3>
 * <ul>
 *   <li><b>Beginner</b> - Basic questions suitable for newcomers</li>
 *   <li><b>Intermediate</b> - Moderately difficult questions</li>
 *   <li><b>Advanced/Expert</b> - Challenging questions for experienced users</li>
 * </ul>
 *
 * <h3>Quiz Status:</h3>
 * <ul>
 *   <li><b>Active</b> - Quiz is available for users to attempt</li>
 *   <li><b>Inactive</b> - Quiz is hidden from users</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see Question
 * @see com.quiz.dao.QuizDAO
 */
public class Quiz {

    /** Unique identifier for the quiz in the database */
    private int id;

    /** Title/name of the quiz displayed to users */
    private String title;

    /** Category classification (e.g., Science, Technology, History) */
    private String category;

    /** Difficulty level: Beginner, Intermediate, or Advanced */
    private String level;

    /** Quiz availability status: Active or Inactive */
    private String status;

    /**
     * Constructs a new Quiz with all required attributes.
     *
     * @param id       The unique identifier for the quiz
     * @param title    The display title of the quiz
     * @param category The category classification
     * @param level    The difficulty level (Beginner, Intermediate, Advanced)
     * @param status   The availability status (Active or Inactive)
     */
    public Quiz(int id, String title, String category, String level, String status) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.level = level;
        this.status = status;
    }

    /**
     * Gets the unique identifier of the quiz.
     *
     * @return The quiz ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the quiz.
     * <p>
     * Typically used when the ID is assigned by the database after insertion.
     * </p>
     *
     * @param id The quiz ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the title of the quiz.
     *
     * @return The quiz title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the quiz.
     *
     * @param title The new title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the category of the quiz.
     *
     * @return The category classification
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the category of the quiz.
     *
     * @param category The new category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Gets the difficulty level of the quiz.
     *
     * @return The level (Beginner, Intermediate, or Advanced)
     */
    public String getLevel() {
        return level;
    }

    /**
     * Sets the difficulty level of the quiz.
     *
     * @param level The new level to set
     */
    public void setLevel(String level) {
        this.level = level;
    }

    /**
     * Gets the status of the quiz.
     *
     * @return The status (Active or Inactive)
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the status of the quiz.
     * <p>
     * Used to activate or deactivate quizzes.
     * </p>
     *
     * @param status The new status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Returns a string representation of the quiz.
     * <p>
     * Returns the title for convenient display in UI components like combo boxes.
     * </p>
     *
     * @return The quiz title
     */
    @Override
    public String toString() {
        return title;
    }
}
