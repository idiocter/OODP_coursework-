package com.quiz.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.quiz.model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Frame displaying quiz results after a user completes a quiz attempt.
 * <p>
 * This frame shows the user's score, percentage, and pass/fail status
 * in a visually appealing card layout. It provides navigation options
 * to return to the dashboard or view attempt history.
 * </p>
 *
 * <h3>Features:</h3>
 * <ul>
 *   <li>Score display with visual feedback (green for pass, red for fail)</li>
 *   <li>Percentage calculation and display</li>
 *   <li>Trophy or encouragement icon based on result</li>
 *   <li>Navigation to dashboard or history view</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuizFrame
 * @see UserDashboard
 */
public class ResultFrame extends JFrame {

    /** The currently logged-in user */
    private User currentUser;

    /** The quiz that was completed */
    private Quiz quiz;

    /** Number of correct answers */
    private int score;

    /** Total number of questions */
    private int total;

    // === Color Constants ===
    /** Primary green color for success states */
    private static final Color PRIMARY_GREEN = Color.decode("#4CAF50");

    /** Dark background color */
    private static final Color BACKGROUND_DARK = Color.decode("#1A1F26");

    /** Red accent color for failure states */
    private static final Color ACCENT_RED = Color.decode("#EF4444");

    /** Card background color */
    private static final Color CARD_COLOR = Color.decode("#2D3436");

    /** Light text color */
    private static final Color TEXT_LIGHT = Color.WHITE;

    /**
     * Constructs a new ResultFrame with quiz attempt results.
     *
     * @param user  The user who completed the quiz
     * @param quiz  The quiz that was completed
     * @param score The number of correct answers
     * @param total The total number of questions
     */
    public ResultFrame(User user, Quiz quiz, int score, int total) {
        this.currentUser = user;
        this.quiz = quiz;
        this.score = score;
        this.total = total;

        // Configure frame properties
        setTitle("Quiz Result - " + quiz.getTitle());
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND_DARK);
        setLayout(new GridBagLayout());

        createUI();
    }

    /**
     * Creates and arranges all UI components for the result display.
     * <p>
     * Builds a centered layout with:
     * <ul>
     *   <li>Title and icon</li>
     *   <li>Score card with percentage</li>
     *   <li>Pass/fail status</li>
     *   <li>Navigation buttons</li>
     * </ul>
     * </p>
     */
    private void createUI() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 40, 10, 40);
        gbc.gridx = 0;
        gbc.weightx = 1;

        // === Title Section ===
        JLabel titleLabel = new JLabel("Assessment Completed", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_GREEN);
        gbc.gridy = 0;
        add(titleLabel, gbc);

        // === Result Icon (Trophy for pass, Encouragement for fail) ===
        JLabel iconLabel = new JLabel(score >= total / 2 ? "🏆" : "💪", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 64));
        gbc.gridy = 1;
        gbc.insets = new Insets(20, 0, 10, 0);
        add(iconLabel, gbc);

        // === Quiz Title Display ===
        JLabel quizLabel = new JLabel(quiz.getTitle().toUpperCase(), SwingConstants.CENTER);
        quizLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        quizLabel.setForeground(Color.LIGHT_GRAY);
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 40, 10, 40);
        add(quizLabel, gbc);

        // === Score Card Section ===
        JPanel scoreCard = new JPanel(new BorderLayout());
        scoreCard.setBackground(CARD_COLOR);
        scoreCard.putClientProperty(FlatClientProperties.STYLE, "arc:25");
        scoreCard.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Calculate percentage and determine pass/fail
        double percentage = (double) score / total * 100;
        boolean passed = percentage >= 50;

        // Center panel for score display
        JPanel centerScorePanel = new JPanel(new GridBagLayout());
        centerScorePanel.setBackground(CARD_COLOR);
        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.gridx = 0;

        // Score text (e.g., "8 / 10")
        JLabel scoreText = new JLabel(score + " / " + total);
        scoreText.setFont(new Font("Segoe UI", Font.BOLD, 54));
        scoreText.setForeground(passed ? PRIMARY_GREEN : ACCENT_RED);
        sgbc.gridy = 0;
        centerScorePanel.add(scoreText, sgbc);

        // "FINAL SCORE" label
        JLabel scoreLabel = new JLabel("FINAL SCORE");
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        scoreLabel.setForeground(Color.GRAY);
        sgbc.gridy = 1;
        sgbc.insets = new Insets(5, 0, 0, 0);
        centerScorePanel.add(scoreLabel, sgbc);

        scoreCard.add(centerScorePanel, BorderLayout.CENTER);

        // Percentage display at bottom of card
        JLabel percentLabel = new JLabel(String.format("%.1f%%", percentage), SwingConstants.CENTER);
        percentLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        percentLabel.setForeground(TEXT_LIGHT);
        percentLabel.setBorder(new EmptyBorder(20, 0, 0, 0));
        scoreCard.add(percentLabel, BorderLayout.SOUTH);

        gbc.gridy = 3;
        gbc.insets = new Insets(20, 40, 20, 40);
        add(scoreCard, gbc);

        // === Pass/Fail Status Label ===
        JLabel statusLabel = new JLabel(passed ? "Result: SUCCESS" : "Result: UNSUCCESSFUL", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusLabel.setForeground(passed ? PRIMARY_GREEN : ACCENT_RED);
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 40, 30, 40);
        add(statusLabel, gbc);

        // === Navigation Buttons ===
        // Return to Dashboard button
        JButton homeBtn = new JButton("Return to Dashboard");
        homeBtn.setBackground(PRIMARY_GREEN);
        homeBtn.setForeground(Color.WHITE);
        homeBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        homeBtn.putClientProperty("JButton.buttonArc", 10);
        homeBtn.addActionListener(e -> {
            dispose();
            new UserDashboard(currentUser).setVisible(true);
        });
        gbc.gridy = 5;
        gbc.insets = new Insets(10, 40, 15, 40);
        add(homeBtn, gbc);

        // View History button
        JButton historyBtn = new JButton("View Performance History");
        historyBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        historyBtn.putClientProperty("JButton.buttonArc", 10);
        historyBtn.addActionListener(e -> {
            dispose();
            UserDashboard dashboard = new UserDashboard(currentUser);
            dashboard.setVisible(true);
            dashboard.showPanel("Attempts");
        });
        gbc.gridy = 6;
        add(historyBtn, gbc);
    }
}
