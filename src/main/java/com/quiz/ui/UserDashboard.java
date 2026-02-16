package com.quiz.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.quiz.dao.*;
import com.quiz.model.*;
import com.quiz.service.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * User dashboard for taking quizzes and viewing personal statistics.
 * <p>
 * This dashboard provides a user-friendly interface for quiz participants to:
 * <ul>
 *   <li>View personal progress statistics (attempts, best score, average)</li>
 *   <li>Configure and start custom quiz assessments</li>
 *   <li>View global leaderboards filtered by category and level</li>
 *   <li>Review attempt history</li>
 *   <li>Update profile information</li>
 * </ul>
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - UI presentation only</li>
 *   <li><b>Open/Closed (OCP)</b> - Uses service interfaces</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Depends on abstractions via ServiceFactory</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see QuizFrame
 * @see ResultFrame
 */
public class UserDashboard extends JFrame {

    /** The currently logged-in user */
    private User currentUser;

    // === UI Components ===
    private JPanel sidebar;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    private java.util.List<JCheckBox> categoryCheckBoxes;
    private JComboBox<String> levelSelector;
    private JSpinner countSpinner;

    // === Service Layer Dependencies (Dependency Inversion Principle) ===
    private final UserService userService;
    private final QuizService quizService;
    private final AttemptService attemptService;

    // === Color Constants ===
    private static final Color SIDEBAR_COLOR = Color.decode("#1A1F26");
    private static final Color PRIMARY_COLOR = Color.decode("#4CAF50");
    private static final Color BACKGROUND_COLOR = Color.decode("#1A1F26");
    private static final Color TEXT_LIGHT = Color.WHITE;
    private static final Color HOVER_COLOR = Color.decode("#2D3436");

    /**
     * Constructs UserDashboard with dependency injection via ServiceFactory.
     * <p>
     * Demonstrates Dependency Inversion Principle - depends on service abstractions.
     * </p>
     *
     * @param user The authenticated user
     */
    public UserDashboard(User user) {
        this.currentUser = user;
        // Dependency Injection via ServiceFactory (DIP)
        this.userService = ServiceFactory.getUserService();
        this.quizService = ServiceFactory.getQuizService();
        this.attemptService = ServiceFactory.getAttemptService();

        setTitle("User Dashboard - " + user.getFirstName());
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        createSidebar();
        createContentPanel();

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        showPanel("Dashboard");
    }

    /**
     * Creates the sidebar navigation panel.
     */
    private void createSidebar() {
        sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

        JLabel titleLabel = new JLabel("QUIZ PRO");
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        sidebar.add(titleLabel);

        addSidebarButton("Dashboard", "Dashboard", "🏠");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Available Quizzes", "AvailableQuizzes", "🧩");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("My Attempts", "Attempts", "📜");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Leaderboard", "Leaderboard", "📊");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Profile", "Profile", "👤");

        sidebar.add(Box.createVerticalGlue());

        addSidebarButton("Logout", "Logout", "🚪");
    }

    private void addSidebarButton(String text, String cardName, String icon) {
        JButton btn = new JButton(icon + "     " + text);
        btn.setMaximumSize(new Dimension(240, 48));
        btn.setPreferredSize(new Dimension(240, 48));
        btn.setBackground(SIDEBAR_COLOR);
        btn.setForeground(TEXT_LIGHT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(0, 25, 0, 0));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.putClientProperty("JButton.buttonArc", 12);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!btn.getForeground().equals(PRIMARY_COLOR)) {
                    btn.setBackground(HOVER_COLOR);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!btn.getForeground().equals(PRIMARY_COLOR)) {
                    btn.setBackground(SIDEBAR_COLOR);
                }
            }
        });

        btn.addActionListener(e -> {
            if (cardName.equals("Logout")) {
                dispose();
                new AuthFrame().setVisible(true);
            } else {
                // Reset other buttons
                for (Component c : sidebar.getComponents()) {
                    if (c instanceof JButton) {
                        c.setForeground(TEXT_LIGHT);
                        c.setBackground(SIDEBAR_COLOR);
                    }
                }
                btn.setForeground(PRIMARY_COLOR);
                showPanel(cardName);
            }
        });

        sidebar.add(btn);
    }

    private void createContentPanel() {
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND_COLOR);

        contentPanel.add(createDashboardPanel(), "Dashboard");
        contentPanel.add(createAvailableQuizzesPanel(), "AvailableQuizzes");
        contentPanel.add(createLeaderboardPanel(), "Leaderboard");
        contentPanel.add(createAttemptsPanel(), "Attempts");
        contentPanel.add(createProfilePanel(), "Profile");
    }

    public void showPanel(String name) {
        cardLayout.show(contentPanel, name);
        switch (name) {
            case "Dashboard":
                refreshDashboard();
                break;
            case "AvailableQuizzes":
                // No refresh needed anymore for static setup
                break;
            case "Leaderboard":
                refreshLeaderboard("All Categories", "All Levels");
                break;
            case "Attempts":
                refreshAttemptTable();
                break;
        }
    }

    // --- DASHBOARD PANEL ---
    private JPanel dashboardStatsPanel;

    /**
     * Refreshes dashboard statistics using service layer.
     * Demonstrates SRP - UI only handles display, services handle data.
     */
    private void refreshDashboard() {
        dashboardStatsPanel.removeAll();

        // Using service layer instead of direct DAO access (DIP)
        int totalAttempts = attemptService.getUserAttemptCount(currentUser.getId());
        int bestScore = attemptService.getUserBestScore(currentUser.getId());
        double avgScore = attemptService.getUserAverageScore(currentUser.getId());
        java.sql.Timestamp lastDate = attemptService.getUserLastAttemptDate(currentUser.getId());

        DecimalFormat df = new DecimalFormat("#.##");
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        String lastDateStr = (lastDate != null) ? sdf.format(lastDate) : "None";

        dashboardStatsPanel.add(createStatCard("Attempted", String.valueOf(totalAttempts)));
        dashboardStatsPanel.add(createStatCard("Best Score", String.valueOf(bestScore)));
        dashboardStatsPanel.add(createStatCard("Avg Score", df.format(avgScore)));
        dashboardStatsPanel.add(createStatCard("Last Attempt", lastDateStr));

        dashboardStatsPanel.revalidate();
        dashboardStatsPanel.repaint();
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Your Progress");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        dashboardStatsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        dashboardStatsPanel.setBackground(BACKGROUND_COLOR);

        panel.add(dashboardStatsPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String label, String value) {
        JPanel card = new JPanel(new BorderLayout(0, 5));
        card.setBackground(Color.WHITE);
        card.putClientProperty(FlatClientProperties.STYLE,
                "arc:20; [light]background: #ffffff; [dark]background: #2d3436");
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel valLabel = new JLabel(value);
        valLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valLabel.setForeground(PRIMARY_COLOR);

        JLabel lblLabel = new JLabel(label.toUpperCase());
        lblLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblLabel.setForeground(Color.decode("#64748B"));
        lblLabel.putClientProperty(FlatClientProperties.STYLE, "");

        card.add(valLabel, BorderLayout.CENTER);
        card.add(lblLabel, BorderLayout.SOUTH);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, PRIMARY_COLOR),
                new EmptyBorder(25, 25, 25, 25)));

        return card;
    }

    private JPanel createAvailableQuizzesPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel title = new JLabel("Assessment Setup");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28)); // Slightly smaller title
        title.setForeground(PRIMARY_COLOR);
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 10, 20, 10);
        panel.add(title, gbc);

        gbc.insets = new Insets(8, 10, 8, 10); // Standard inner insets

        gbc.gridwidth = 1;
        gbc.gridy++;
        JLabel lblLevel = new JLabel("Choose Difficulty Level:");
        lblLevel.setForeground(TEXT_LIGHT);
        lblLevel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(lblLevel, gbc);

        levelSelector = new JComboBox<>(new String[] { "Beginner", "Intermediate", "Expert" });
        gbc.gridx = 1;
        panel.add(levelSelector, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lblCats = new JLabel("Select Categories:");
        lblCats.setForeground(TEXT_LIGHT);
        lblCats.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(lblCats, gbc);

        String[] cats = { "General Knowledge", "Science", "Technology", "History", "Geography", "Java Programming",
                "Mathematics", "Art & Literature", "Sports", "Music", "Entertainment", "Movies" };

        JPanel checkPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        checkPanel.setBackground(Color.decode("#2D3436"));
        checkPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        categoryCheckBoxes = new java.util.ArrayList<>();

        for (String cat : cats) {
            JCheckBox cb = new JCheckBox(cat);
            cb.setBackground(Color.decode("#2D3436"));
            cb.setForeground(TEXT_LIGHT);
            cb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            categoryCheckBoxes.add(cb);
            checkPanel.add(cb);
        }

        JScrollPane catScroll = new JScrollPane(checkPanel);
        catScroll.setPreferredSize(new Dimension(350, 130));
        catScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        catScroll.setBorder(BorderFactory.createLineBorder(Color.decode("#454545")));
        gbc.gridx = 1;
        panel.add(catScroll, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lblCount = new JLabel("Number of Questions:");
        lblCount.setForeground(TEXT_LIGHT);
        lblCount.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(lblCount, gbc);

        countSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 50, 1));
        gbc.gridx = 1;
        panel.add(countSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton startBtn = new JButton("START ASSESSMENT");
        startBtn.setBackground(PRIMARY_COLOR);
        startBtn.setForeground(Color.WHITE);
        startBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        startBtn.setPreferredSize(new Dimension(0, 50));
        startBtn.addActionListener(e -> startCustomQuiz());
        panel.add(startBtn, gbc);

        return panel;
    }

    /**
     * Starts a custom quiz assessment using service layer.
     * Demonstrates DIP - delegates business logic to QuizService.
     */
    private void startCustomQuiz() {
        String level = (String) levelSelector.getSelectedItem();
        List<String> selectedCats = new java.util.ArrayList<>();
        for (JCheckBox cb : categoryCheckBoxes) {
            if (cb.isSelected()) {
                selectedCats.add(cb.getText());
            }
        }
        int count = (int) countSpinner.getValue();

        if (selectedCats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select at least one category.");
            return;
        }

        // Using service layer for business logic (DIP, SRP)
        List<Question> finalQuestions = quizService.getQuestionsForAssessment(selectedCats, level, count);

        if (finalQuestions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions found for the selected criteria.");
            return;
        }


        // Create a virtual quiz for the frame
        Quiz virtualQuiz = new Quiz(1, "Assessment: " + level, String.join(", ", selectedCats), level, "Active");

        dispose();
        new QuizFrame(currentUser, virtualQuiz, finalQuestions).setVisible(true);
    }

    // --- LEADERBOARD PANEL ---
    private JComboBox<String> leaderboardCatFilter;
    private JComboBox<String> leaderboardLevelFilter;
    private JTable leaderboardTable;
    private DefaultTableModel leaderboardTableModel;

    private JPanel createLeaderboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Global Leaderboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(PRIMARY_COLOR);

        JPanel topBox = new JPanel(new BorderLayout());
        topBox.setBackground(BACKGROUND_COLOR);
        topBox.add(title, BorderLayout.WEST);

        leaderboardCatFilter = new JComboBox<>(new String[] { "All Categories", "General Knowledge", "Science",
                "Technology", "History", "Geography", "Java Programming", "Mathematics", "Art & Literature", "Sports",
                "Music", "Entertainment", "Movies" });
        leaderboardCatFilter.addActionListener(e -> refreshLeaderboardFromFilters());

        leaderboardLevelFilter = new JComboBox<>(new String[] { "All Levels", "Beginner", "Intermediate", "Expert" });
        leaderboardLevelFilter.addActionListener(e -> refreshLeaderboardFromFilters());

        JPanel filterP = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        filterP.setBackground(BACKGROUND_COLOR);

        JLabel lLbl = new JLabel("Level: ");
        lLbl.setForeground(TEXT_LIGHT);
        filterP.add(lLbl);
        filterP.add(leaderboardLevelFilter);

        JLabel fLbl = new JLabel("Category: ");
        fLbl.setForeground(TEXT_LIGHT);
        filterP.add(fLbl);
        filterP.add(leaderboardCatFilter);

        topBox.add(filterP, BorderLayout.EAST);
        panel.add(topBox, BorderLayout.NORTH);

        String[] cols = { "Rank", "User", "Category", "Level", "Score", "Questions", "Time (s)" };
        leaderboardTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        leaderboardTable = new JTable(leaderboardTableModel);
        panel.add(new JScrollPane(leaderboardTable), BorderLayout.CENTER);

        return panel;
    }

    private void refreshLeaderboardFromFilters() {
        refreshLeaderboard((String) leaderboardCatFilter.getSelectedItem(),
                (String) leaderboardLevelFilter.getSelectedItem());
    }

    /**
     * Refreshes leaderboard using service layer.
     * Demonstrates DIP - delegates filtering logic to service.
     */
    private void refreshLeaderboard(String category, String level) {
        leaderboardTableModel.setRowCount(0);
        // Using service layer for filtered data (DIP)
        List<Attempt> filtered = attemptService.getLeaderboardAttempts(category, level);
        int rank = 1;
        for (Attempt a : filtered) {
            leaderboardTableModel.addRow(new Object[] {
                    rank++, a.getUserEmail(), a.getQuizCategory(), a.getQuizLevel(), a.getScore(),
                    a.getTotalMarks(), a.getTimeTaken()
            });
        }
    }

    // --- ATTEMPTS HISTORY ---
    private JTable attemptTable;
    private DefaultTableModel attemptTableModel;

    private JPanel createAttemptsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("My Attempts History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        panel.add(title, BorderLayout.NORTH);

        String[] cols = { "ID", "Quiz", "Score", "Total", "Time (s)", "Date" };
        attemptTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        attemptTable = new JTable(attemptTableModel);
        panel.add(new JScrollPane(attemptTable), BorderLayout.CENTER);

        return panel;
    }

    /**
     * Refreshes attempt history using service layer.
     */
    private void refreshAttemptTable() {
        attemptTableModel.setRowCount(0);
        // Using service layer (DIP)
        List<Attempt> attempts = attemptService.getAttemptsByUser(currentUser.getId());
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy HH:mm");
        for (Attempt a : attempts) {
            attemptTableModel.addRow(new Object[] {
                    a.getId(), a.getQuizTitle(), a.getScore(), a.getTotalMarks(), a.getTimeTaken(),
                    sdf.format(a.getAttemptDate())
            });
        }
    }

    // --- PROFILE PANEL ---
    private JTextField nameField;

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(50, 50, 50, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;

        JLabel title = new JLabel("Profile Settings");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("First Name:"), gbc);
        nameField = new JTextField(currentUser.getFirstName());
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Email:"), gbc);
        JTextField emailDisplay = new JTextField(currentUser.getEmail());
        emailDisplay.setEditable(false);
        gbc.gridx = 1;
        panel.add(emailDisplay, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        panel.add(new JLabel("Role:"), gbc);
        JTextField roleDisplay = new JTextField(currentUser.getRole());
        roleDisplay.setEditable(false);
        gbc.gridx = 1;
        panel.add(roleDisplay, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton saveBtn = new JButton("Update Profile");
        saveBtn.setBackground(PRIMARY_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.addActionListener(e -> {
            String newName = nameField.getText().trim();
            if (!newName.isEmpty()) {
                // Using service layer (DIP)
                userService.updateUserProfile(currentUser.getId(), newName);
                JOptionPane.showMessageDialog(this, "Profile updated!");
            }
        });
        panel.add(saveBtn, gbc);

        return panel;
    }
}
