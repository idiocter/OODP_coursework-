package com.quiz.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.quiz.dao.*;
import com.quiz.model.*;
import com.quiz.service.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * Interactive quiz-taking frame with timer and navigation controls.
 * <p>
 * This frame presents quiz questions one at a time with a countdown timer
 * for each question. Users can navigate between questions and submit their
 * answers when ready. The quiz automatically advances or submits when time
 * runs out.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - UI presentation and quiz flow only</li>
 *   <li><b>Open/Closed (OCP)</b> - Uses ScoreCalculator for extensible scoring</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Depends on service abstractions</li>
 * </ul>
 *
 * <h3>Features:</h3>
 * <ul>
 *   <li>Per-question countdown timer (60 seconds each)</li>
 *   <li>Previous/Next navigation between questions</li>
 *   <li>Answer persistence - remembers selections when navigating</li>
 *   <li>Progress indicator showing current question</li>
 *   <li>Confirmation dialog before submission</li>
 *   <li>Unanswered question warning</li>
 *   <li>Automatic submission when time expires</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see UserDashboard
 * @see ResultFrame
 * @see Question
 */
public class QuizFrame extends JFrame {

    /** Current user taking the quiz */
    private User currentUser;

    /** The quiz being taken */
    private Quiz quiz;

    /** List of questions for this quiz */
    private List<Question> questions;

    /** Current question index */
    private int currentQuestionIndex = 0;

    /** User's score */
    private int score = 0;

    /** Time remaining for current question (seconds) */
    private int timeLeft;

    /** Total time taken for the quiz (seconds) */
    private int totalTimeTaken = 0;

    /** Timer for countdown */
    private Timer timer;

    // === UI Components ===
    private JLabel questionLabel;
    private JRadioButton[] options;
    private ButtonGroup optionsGroup;
    private JButton nextButton;
    private JButton prevButton;
    private JLabel timerLabel;
    private JLabel progressLabel;

    // === Service Layer Dependencies (DIP) ===
    private final AttemptService attemptService;
    private final ScoreCalculator scoreCalculator;

    // === Color Constants ===
    private static final Color PRIMARY_GREEN = Color.decode("#4CAF50");
    private static final Color BACKGROUND_DARK = Color.decode("#1A1F26");
    private static final Color CARD_WHITE = Color.WHITE;
    private static final Color HEADER_COLOR = Color.decode("#2D3436");
    private static final Color SECONDARY_TEXT = Color.decode("#A0A0A0");

    /**
     * Constructs a QuizFrame with service layer dependency injection.
     *
     * @param user The user taking the quiz
     * @param quiz The quiz being taken
     * @param questions The list of questions
     */
    public QuizFrame(User user, Quiz quiz, List<Question> questions) {
        this.currentUser = user;
        this.quiz = quiz;
        this.questions = questions;
        java.util.Collections.shuffle(this.questions); // Shuffle the questions before displaying

        // Dependency Injection via ServiceFactory (DIP)
        this.attemptService = ServiceFactory.getAttemptService();
        this.scoreCalculator = new StandardScoreCalculator();

        this.timeLeft = 60; // 1 minute PER question

        setTitle("Quiz: " + quiz.getTitle());
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND_DARK);
        setLayout(new BorderLayout());

        createTopPanel();
        createCenterPanel();
        createBottomPanel();

        displayQuestion();
        startTimer();
    }

    private void createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(HEADER_COLOR);
        topPanel.setBorder(new EmptyBorder(20, 40, 20, 40));

        JLabel titleLabel = new JLabel(quiz.getTitle().toUpperCase());
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.putClientProperty(FlatClientProperties.STYLE, "");
        topPanel.add(titleLabel, BorderLayout.WEST);

        timerLabel = new JLabel("TIME REMAINING: 00:00");
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        topPanel.add(timerLabel, BorderLayout.EAST);

        // Progress Bar at the bottom of top panel
        JProgressBar progressBar = new JProgressBar(0, questions.size());
        progressBar.setValue(currentQuestionIndex + 1);
        progressBar.setForeground(PRIMARY_GREEN);
        progressBar.setBackground(HEADER_COLOR.brighter());
        progressBar.setPreferredSize(new Dimension(0, 5));
        progressBar.putClientProperty("JProgressBar.arc", 0);
        topPanel.add(progressBar, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
    }

    private void createCenterPanel() {
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(BACKGROUND_DARK);
        centerPanel.setBorder(new EmptyBorder(30, 60, 30, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;

        // Card Container
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBackground(CARD_WHITE);
        cardPanel.setBorder(new EmptyBorder(50, 60, 50, 60));
        cardPanel.putClientProperty(FlatClientProperties.STYLE, "arc:30");

        progressLabel = new JLabel("Step " + (currentQuestionIndex + 1) + " of " + questions.size());
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressLabel.setForeground(SECONDARY_TEXT);
        cardPanel.add(progressLabel, gbc_placeholder_1());

        questionLabel = new JLabel("Question Text goes here...");
        questionLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        questionLabel.setForeground(Color.decode("#1A1F26"));
        cardPanel.add(questionLabel, gbc_placeholder_2());

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 0, 15));
        optionsPanel.setBackground(CARD_WHITE);
        options = new JRadioButton[4];
        optionsGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("Segoe UI", Font.PLAIN, 16));
            options[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            options[i].putClientProperty(FlatClientProperties.STYLE,
                    "margin: 12,25,12,25; [light]background: #F8FAFC; [light]selectedBackground: #4CAF50; [light]selectedForeground: #FFFFFF; [dark]background: #2D3436; [dark]selectedBackground: #4CAF50; [dark]selectedForeground: #FFFFFF");
            options[i].putClientProperty("JRadioButton.arc", 15);
            options[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.decode("#E2E8F0"), 1),
                    new EmptyBorder(5, 5, 5, 5)));
            optionsGroup.add(options[i]);
            optionsPanel.add(options[i]);
        }

        cardPanel.add(optionsPanel, gbc_placeholder_3());

        centerPanel.add(cardPanel, gbc);
        add(centerPanel, BorderLayout.CENTER);
    }

    private GridBagConstraints gbc_placeholder_1() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.insets = new Insets(0, 0, 15, 0);
        return gbc;
    }

    private GridBagConstraints gbc_placeholder_2() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 1;
        gbc.insets = new Insets(0, 0, 45, 0);
        return gbc;
    }

    private GridBagConstraints gbc_placeholder_3() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 1;
        return gbc;
    }

    private void createBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BACKGROUND_DARK);
        bottomPanel.setBorder(new EmptyBorder(0, 60, 40, 60));

        prevButton = new JButton("Previous Question");
        prevButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        prevButton.putClientProperty(FlatClientProperties.STYLE, "");
        prevButton.putClientProperty("JButton.buttonArc", 10);
        prevButton.addActionListener(e -> navigate(-1));
        bottomPanel.add(prevButton, BorderLayout.WEST);

        nextButton = new JButton("Next Question");
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setBackground(HEADER_COLOR);
        nextButton.setForeground(Color.WHITE);
        nextButton.putClientProperty(FlatClientProperties.STYLE, "arc:10");
        nextButton.addActionListener(e -> navigate(1));
        bottomPanel.add(nextButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private String[] selectedAnswers;

    private void displayQuestion() {
        if (selectedAnswers == null)
            selectedAnswers = new String[questions.size()];

        Question q = questions.get(currentQuestionIndex);
        progressLabel.setText("Step " + (currentQuestionIndex + 1) + " of " + questions.size());
        questionLabel.setText("<html><body style='width: 500px'>" + q.getQuestionText() + "</body></html>");

        options[0].setText(q.getOptionA());
        options[1].setText(q.getOptionB());
        options[2].setText(q.getOptionC());
        options[3].setText(q.getOptionD());

        optionsGroup.clearSelection();
        String saved = selectedAnswers[currentQuestionIndex];
        if (saved != null) {
            for (JRadioButton rb : options) {
                if (rb.getText().equals(saved)) {
                    rb.setSelected(true);
                    break;
                }
            }
        }

        prevButton.setEnabled(currentQuestionIndex > 0);
        if (currentQuestionIndex == questions.size() - 1) {
            nextButton.setText("Submit Assessment");
            nextButton.setBackground(PRIMARY_GREEN);
        } else {
            nextButton.setText("Next Question");
            nextButton.setBackground(HEADER_COLOR);
        }
    }

    private void navigate(int direction) {
        // Save current answer
        for (JRadioButton rb : options) {
            if (rb.isSelected()) {
                selectedAnswers[currentQuestionIndex] = rb.getText();
                break;
            }
        }

        if (direction == 1 && currentQuestionIndex == questions.size() - 1) {
            confirmSubmit();
            return;
        }

        currentQuestionIndex += direction;
        timeLeft = 60; // Reset timer for new question
        displayQuestion();
    }

    private void startTimer() {
        timer = new Timer(1000, e -> {
            timeLeft--;
            totalTimeTaken++;
            if (timeLeft <= 0) {
                if (currentQuestionIndex < questions.size() - 1) {
                    navigate(1);
                } else {
                    timer.stop();
                    JOptionPane.showMessageDialog(this, "Time is up! Submitting your quiz.");
                    submitQuiz();
                }
            } else {
                updateTimerLabel();
            }
        });
        timer.start();
        updateTimerLabel();
    }

    private void updateTimerLabel() {
        timerLabel.setText(String.format("Time: %02ds", timeLeft));
        if (timeLeft < 10) {
            timerLabel.setForeground(Color.RED);
        }
    }

    private void confirmSubmit() {
        int unanswered = 0;
        for (String ans : selectedAnswers)
            if (ans == null)
                unanswered++;

        String msg = "Are you sure you want to submit?";
        if (unanswered > 0)
            msg += "\nYou have " + unanswered + " unanswered questions.";

        if (JOptionPane.showConfirmDialog(this, msg, "Confirm Submission",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            submitQuiz();
        }
    }

    private void submitQuiz() {
        if (timer != null)
            timer.stop();

        // Final save for current question
        for (JRadioButton rb : options) {
            if (rb.isSelected()) {
                selectedAnswers[currentQuestionIndex] = rb.getText();
                break;
            }
        }

        // Calculate score
        score = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getCorrectAnswer().equals(selectedAnswers[i])) {
                score++;
            }
        }

        // Record attempt using service layer (DIP)
        Attempt attempt = new Attempt(0, currentUser.getId(), quiz.getId(), score, questions.size(), totalTimeTaken,
                null);
        attempt.setQuizCategory(quiz.getCategory());
        attempt.setQuizLevel(quiz.getLevel());
        attemptService.recordAttempt(attempt);

        showResult();
    }

    /**
     * Shows the result frame with score details.
     */
    private void showResult() {
        dispose();
        new ResultFrame(currentUser, quiz, score, questions.size()).setVisible(true);
    }
}
