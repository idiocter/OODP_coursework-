package com.quiz.model;

/**
 * Represents a question in a quiz.
 * <p>
 * Each question belongs to a specific quiz and contains the question text,
 * four multiple-choice options (A, B, C, D), the correct answer, and a
 * difficulty level. Questions are the core content units of the quiz system.
 * </p>
 *
 * <h3>Question Structure:</h3>
 * <ul>
 *   <li>Question text - The actual question being asked</li>
 *   <li>Four options (A-D) - Multiple choice answers</li>
 *   <li>Correct answer - The text of the correct option</li>
 *   <li>Difficulty - Matches the quiz's difficulty level</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see Quiz
 * @see com.quiz.dao.QuestionDAO
 */
public class Question {

    /** Unique identifier for the question in the database */
    private int id;

    /** The question text displayed to users */
    private String questionText;

    /** First answer option (A) */
    private String optionA;

    /** Second answer option (B) */
    private String optionB;

    /** Third answer option (C) */
    private String optionC;

    /** Fourth answer option (D) */
    private String optionD;

    /** The correct answer text (matches one of the options) */
    private String correctAnswer;

    /** Difficulty level: Beginner, Intermediate, or Advanced */
    private String difficulty;

    /** Foreign key reference to the parent quiz */
    private int quizId;

    /**
     * Constructs a new Question with all required attributes.
     *
     * @param id            The unique identifier for the question
     * @param questionText  The question text to display
     * @param optionA       First answer option
     * @param optionB       Second answer option
     * @param optionC       Third answer option
     * @param optionD       Fourth answer option
     * @param correctAnswer The correct answer text
     * @param difficulty    The difficulty level (Beginner, Intermediate, Advanced)
     * @param quizId        The ID of the quiz this question belongs to
     */
    public Question(int id, String questionText, String optionA, String optionB, String optionC, String optionD,
            String correctAnswer, String difficulty, int quizId) {
        this.id = id;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
        this.difficulty = difficulty;
        this.quizId = quizId;
    }

    /**
     * Gets the unique identifier of the question.
     *
     * @return The question ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the question.
     *
     * @param id The question ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the question text.
     *
     * @return The question text displayed to users
     */
    public String getQuestionText() {
        return questionText;
    }

    /**
     * Sets the question text.
     *
     * @param questionText The new question text
     */
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    /**
     * Gets option A.
     *
     * @return The first answer option
     */
    public String getOptionA() {
        return optionA;
    }

    /**
     * Sets option A.
     *
     * @param optionA The first answer option to set
     */
    public void setOptionA(String optionA) {
        this.optionA = optionA;
    }

    /**
     * Gets option B.
     *
     * @return The second answer option
     */
    public String getOptionB() {
        return optionB;
    }

    /**
     * Sets option B.
     *
     * @param optionB The second answer option to set
     */
    public void setOptionB(String optionB) {
        this.optionB = optionB;
    }

    /**
     * Gets option C.
     *
     * @return The third answer option
     */
    public String getOptionC() {
        return optionC;
    }

    /**
     * Sets option C.
     *
     * @param optionC The third answer option to set
     */
    public void setOptionC(String optionC) {
        this.optionC = optionC;
    }

    /**
     * Gets option D.
     *
     * @return The fourth answer option
     */
    public String getOptionD() {
        return optionD;
    }

    /**
     * Sets option D.
     *
     * @param optionD The fourth answer option to set
     */
    public void setOptionD(String optionD) {
        this.optionD = optionD;
    }

    /**
     * Gets the correct answer.
     *
     * @return The correct answer text
     */
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Sets the correct answer.
     *
     * @param correctAnswer The correct answer text to set
     */
    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    /**
     * Gets the difficulty level.
     *
     * @return The difficulty level (Beginner, Intermediate, or Advanced)
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the difficulty level.
     *
     * @param difficulty The difficulty level to set
     */
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Gets the ID of the parent quiz.
     *
     * @return The quiz ID this question belongs to
     */
    public int getQuizId() {
        return quizId;
    }

    /**
     * Sets the ID of the parent quiz.
     *
     * @param quizId The quiz ID to set
     */
    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }
}
