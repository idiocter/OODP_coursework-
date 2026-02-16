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
import java.util.List;

/**
 * Administrative dashboard for managing quizzes, questions, users, and viewing reports.
 * <p>
 * This dashboard provides a comprehensive interface for administrators to:
 * <ul>
 *   <li>View overview statistics (total quizzes, users, top scores)</li>
 *   <li>Create, edit, and delete quizzes</li>
 *   <li>Manage quiz questions</li>
 *   <li>View and manage user accounts (block/unblock)</li>
 *   <li>View quiz results and competition reports</li>
 * </ul>
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - UI presentation only, business logic in services</li>
 *   <li><b>Open/Closed (OCP)</b> - Uses service interfaces for extensibility</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Depends on service abstractions via ServiceFactory</li>
 * </ul>
 *
 * <h3>UI Structure:</h3>
 * <ul>
 *   <li><b>Sidebar</b> - Navigation menu with hover effects</li>
 *   <li><b>Content Panel</b> - CardLayout for switching between views</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see UserService
 * @see QuizService
 * @see AttemptService
 */
public class AdminDashboard extends JFrame {

    // === UI Components ===
    private JPanel sidebar;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    // === Service Layer Dependencies (Dependency Inversion Principle) ===
    private final UserService userService;
    private final QuizService quizService;
    private final AttemptService attemptService;

    // === Table Components ===
    private JTable quizTable;
    private DefaultTableModel quizTableModel;
    private JTable qTable;
    private DefaultTableModel qTableModel;

    // === Color Constants ===
    private static final Color SIDEBAR_COLOR = Color.decode("#1A1F26");
    private static final Color PRIMARY_COLOR = Color.decode("#4CAF50");
    private static final Color BACKGROUND_COLOR = Color.decode("#1A1F26");
    private static final Color TEXT_LIGHT = Color.WHITE;
    private static final Color HOVER_COLOR = Color.decode("#2D3436");
    private static final Color CARD_COLOR = Color.decode("#2D3436");

    /** Available quiz categories */
    private static final String[] CATEGORIES = {
            "General Knowledge", "Science", "Technology", "History", "Geography",
            "Java Programming", "Mathematics", "Art & Literature", "Sports",
            "Music", "Entertainment", "Movies"
    };

    /**
     * Constructs AdminDashboard with dependency injection via ServiceFactory.
     * <p>
     * Demonstrates Dependency Inversion Principle - depends on service abstractions.
     * </p>
     *
     * @param user The authenticated admin user
     */
    public AdminDashboard(User user) {
        // Dependency Injection via ServiceFactory (DIP)
        this.userService = ServiceFactory.getUserService();
        this.quizService = ServiceFactory.getQuizService();
        this.attemptService = ServiceFactory.getAttemptService();

        setTitle("Admin Dashboard - Quiz Application");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        createSidebar();
        createContentPanel();

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Initial view
        showPanel("Dashboard");
    }

    /**
     * Constructor with explicit service injection for testing.
     * <p>
     * Demonstrates constructor-based dependency injection.
     * </p>
     *
     * @param user The authenticated admin user
     * @param userService The UserService implementation
     * @param quizService The QuizService implementation
     * @param attemptService The AttemptService implementation
     */
    public AdminDashboard(User user, UserService userService,
                          QuizService quizService, AttemptService attemptService) {
        this.userService = userService;
        this.quizService = quizService;
        this.attemptService = attemptService;

        setTitle("Admin Dashboard - Quiz Application");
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

        JLabel titleLabel = new JLabel("ADMIN PRO");
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        sidebar.add(titleLabel);

        addSidebarButton("Dashboard", "Dashboard", "📊");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Manage Quiz & Questions", "ManageContent", "📋");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Users", "Users", "☺");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Results", "Results", "🏆");
        sidebar.add(Box.createVerticalStrut(5));
        addSidebarButton("Competition Report", "CompReport", "📈");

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
        contentPanel.add(createManageContentPanel(), "ManageContent");
        contentPanel.add(createUsersPanel(), "Users");
        contentPanel.add(createResultsPanel(), "Results");
        contentPanel.add(createCompReportPanel(), "CompReport");
    }

    private void showPanel(String name) {
        cardLayout.show(contentPanel, name);
        // Refresh data when switching panels
        switch (name) {
            case "Dashboard":
                refreshDashboard();
                break;
            case "ManageContent":
                refreshQuizTable();
                break;
            case "Users":
                refreshUserTable();
                break;
            case "Results":
                refreshResultsTable();
                break;
            case "CompReport":
                refreshCompReport();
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
        dashboardStatsPanel.add(createStatCard("Quizzes", String.valueOf(quizService.getTotalQuizCount())));
        dashboardStatsPanel.add(createStatCard("Users", String.valueOf(userService.getTotalUserCount())));
        dashboardStatsPanel
                .add(createStatCard("Beginner Top", String.valueOf(attemptService.getHighestScoreByLevel("Beginner"))));
        dashboardStatsPanel
                .add(createStatCard("Adv Top", String.valueOf(attemptService.getHighestScoreByLevel("Advanced"))));
        dashboardStatsPanel.revalidate();
        dashboardStatsPanel.repaint();
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_LIGHT);
        title.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        dashboardStatsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        dashboardStatsPanel.setBackground(BACKGROUND_COLOR);

        panel.add(dashboardStatsPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String label, String value) {
        JPanel card = new JPanel(new BorderLayout(0, 5));
        card.setBackground(CARD_COLOR);
        card.putClientProperty(FlatClientProperties.STYLE,
                "arc:20; [light]background: #2d3436; [dark]background: #2d3436");
        card.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel valLabel = new JLabel(value);
        valLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valLabel.setForeground(PRIMARY_COLOR);

        JLabel lblLabel = new JLabel(label.toUpperCase());
        lblLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblLabel.setForeground(SECONDARY_COLOR);
        lblLabel.putClientProperty(FlatClientProperties.STYLE, "");

        card.add(valLabel, BorderLayout.CENTER);
        card.add(lblLabel, BorderLayout.SOUTH);

        // Add a subtle bottom border hint
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, PRIMARY_COLOR),
                new EmptyBorder(25, 25, 25, 25)));

        return card;
    }

    private static final Color SECONDARY_COLOR = Color.decode("#64748B");

    // --- INTEGRATED MANAGE CONTENT PANEL ---
    private JPanel createManageContentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Top Part: Quiz Management
        JPanel quizPanel = new JPanel(new BorderLayout(10, 10));
        quizPanel.setBackground(BACKGROUND_COLOR);
        quizPanel.setPreferredSize(new Dimension(0, 300));

        JPanel quizTop = new JPanel(new BorderLayout());
        quizTop.setBackground(BACKGROUND_COLOR);

        JPanel quizTitlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        quizTitlePanel.setBackground(BACKGROUND_COLOR);
        JLabel quizTitle = new JLabel("Quizzes");
        quizTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        quizTitle.setForeground(TEXT_LIGHT);
        quizTitlePanel.add(quizTitle);

        JComboBox<String> catFilter = new JComboBox<>();
        catFilter.addItem("All Categories");
        for (String c : CATEGORIES)
            catFilter.addItem(c);
        catFilter.addActionListener(e -> refreshQuizTable((String) catFilter.getSelectedItem()));
        JLabel filterLbl = new JLabel("Filter:");
        filterLbl.setForeground(TEXT_LIGHT);
        quizTitlePanel.add(filterLbl);
        quizTitlePanel.add(catFilter);

        quizTop.add(quizTitlePanel, BorderLayout.WEST);

        JButton addQuizBtn = new JButton("+ Add Quiz");
        addQuizBtn.setBackground(PRIMARY_COLOR);
        addQuizBtn.setForeground(Color.WHITE);
        addQuizBtn.addActionListener(e -> showQuizForm(null));
        quizTop.add(addQuizBtn, BorderLayout.EAST);
        quizPanel.add(quizTop, BorderLayout.NORTH);

        String[] quizCols = { "ID", "Title", "Category", "Status" };
        quizTableModel = new DefaultTableModel(quizCols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        quizTable = new JTable(quizTableModel);
        quizTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                refreshQuestionTable();
            }
        });
        quizPanel.add(new JScrollPane(quizTable), BorderLayout.CENTER);

        JPanel quizActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        quizActions.setBackground(BACKGROUND_COLOR);
        JButton editQuizBtn = new JButton("Edit Quiz");
        JButton delQuizBtn = new JButton("Delete Quiz");
        editQuizBtn.addActionListener(e -> {
            int row = quizTable.getSelectedRow();
            if (row != -1) {
                int id = (int) quizTableModel.getValueAt(row, 0);
                // Using service layer (DIP)
                showQuizForm(quizService.getQuizById(id));
            }
        });
        delQuizBtn.addActionListener(e -> {
            int row = quizTable.getSelectedRow();
            if (row != -1) {
                int id = (int) quizTableModel.getValueAt(row, 0);
                if (JOptionPane.showConfirmDialog(this, "Delete quiz and all its questions?", "Confirm",
                        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    // Using service layer (DIP)
                    quizService.deleteQuiz(id);
                    refreshQuizTable();
                    refreshQuestionTable();
                }
            }
        });
        quizActions.add(editQuizBtn);
        quizActions.add(delQuizBtn);
        quizPanel.add(quizActions, BorderLayout.SOUTH);

        // Bottom Part: Question Management
        JPanel qPanel = new JPanel(new BorderLayout(10, 10));
        qPanel.setBackground(BACKGROUND_COLOR);

        JPanel qTop = new JPanel(new BorderLayout());
        qTop.setBackground(BACKGROUND_COLOR);
        JLabel qTitleLabel = new JLabel("Questions (Select Quiz Above)");
        qTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        qTitleLabel.setForeground(TEXT_LIGHT);
        qTop.add(qTitleLabel, BorderLayout.WEST);

        JButton addQBtn = new JButton("+ Add Question");
        addQBtn.setBackground(PRIMARY_COLOR);
        addQBtn.setForeground(Color.WHITE);
        addQBtn.addActionListener(e -> showQuestionForm(null));
        qTop.add(addQBtn, BorderLayout.EAST);
        qPanel.add(qTop, BorderLayout.NORTH);

        String[] qCols = { "ID", "Question", "Correct Answer", "Difficulty" };
        qTableModel = new DefaultTableModel(qCols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        qTable = new JTable(qTableModel);
        qPanel.add(new JScrollPane(qTable), BorderLayout.CENTER);

        JPanel qActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        qActions.setBackground(BACKGROUND_COLOR);
        JButton editQBtn = new JButton("Edit Question");
        JButton delQBtn = new JButton("Delete Question");
        editQBtn.addActionListener(e -> {
            int row = qTable.getSelectedRow();
            if (row != -1) {
                int id = (int) qTableModel.getValueAt(row, 0);
                showQuestionForm(id);
            }
        });
        delQBtn.addActionListener(e -> {
            int row = qTable.getSelectedRow();
            if (row != -1) {
                int id = (int) qTableModel.getValueAt(row, 0);
                if (JOptionPane.showConfirmDialog(this, "Delete this question?", "Confirm",
                        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    quizService.deleteQuestion(id);  // Using service layer (DIP)
                    refreshQuestionTable();
                }
            }
        });
        qActions.add(editQBtn);
        qActions.add(delQBtn);
        qPanel.add(qActions, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, quizPanel, qPanel);
        split.setDividerLocation(300);
        split.setBackground(BACKGROUND_COLOR);
        split.setBorder(null);
        mainPanel.add(split, BorderLayout.CENTER);

        refreshQuizTable();
        return mainPanel;
    }

    private void refreshQuizTable() {
        refreshQuizTable("All Categories");
    }

    /**
     * Refreshes quiz table using service layer.
     */
    private void refreshQuizTable(String category) {
        quizTableModel.setRowCount(0);
        // Using service layer for data access (DIP)
        List<Quiz> quizzes = quizService.getQuizzesByCategory(category);
        for (Quiz q : quizzes) {
            quizTableModel.addRow(new Object[] { q.getId(), q.getTitle(), q.getCategory(), q.getStatus() });
        }
    }

    /**
     * Refreshes question table using service layer.
     */
    private void refreshQuestionTable() {
        qTableModel.setRowCount(0);
        int row = quizTable.getSelectedRow();
        if (row != -1) {
            int quizId = (int) quizTableModel.getValueAt(row, 0);
            // Using service layer (DIP)
            List<Question> questions = quizService.getQuestionsByQuizId(quizId);
            for (Question q : questions) {
                qTableModel.addRow(
                        new Object[] { q.getId(), q.getQuestionText(), q.getCorrectAnswer(), q.getDifficulty() });
            }
        }
    }

    /**
     * Shows quiz add/edit form dialog.
     * Uses service layer for data operations (DIP).
     */
    private void showQuizForm(Quiz quiz) {
        JTextField titleF = new JTextField(quiz != null ? quiz.getTitle() : "");
        JComboBox<String> catF = new JComboBox<>(CATEGORIES);
        if (quiz != null)
            catF.setSelectedItem(quiz.getCategory());
        JComboBox<String> levelF = new JComboBox<>(new String[] { "Beginner", "Intermediate", "Expert" });
        if (quiz != null)
            levelF.setSelectedItem(quiz.getLevel());
        JComboBox<String> statusF = new JComboBox<>(new String[] { "Active", "Inactive" });
        if (quiz != null)
            statusF.setSelectedItem(quiz.getStatus());

        Object[] msg = { "Title:", titleF, "Category:", catF, "Level:", levelF, "Status:", statusF };
        int opt = JOptionPane.showConfirmDialog(null, msg, quiz == null ? "Add Quiz" : "Edit Quiz",
                JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            String selectedLevel = (String) levelF.getSelectedItem();
            if (quiz == null) {
                // Using service layer (DIP)
                quizService.createQuiz(new Quiz(0, titleF.getText(), (String) catF.getSelectedItem(), selectedLevel,
                        (String) statusF.getSelectedItem()));
            } else {
                quiz.setTitle(titleF.getText());
                quiz.setCategory((String) catF.getSelectedItem());
                quiz.setLevel(selectedLevel);
                quiz.setStatus((String) statusF.getSelectedItem());
                quizService.updateQuiz(quiz);
            }
            refreshQuizTable();
        }
    }

    /**
     * Shows question add/edit form dialog.
     * Uses service layer for data operations (DIP).
     */
    private void showQuestionForm(Integer qId) {
        int quizRow = quizTable.getSelectedRow();
        if (quizRow == -1 && qId == null) {
            JOptionPane.showMessageDialog(this, "Select a quiz first");
            return;
        }

        int quizId = (qId == null) ? (int) quizTableModel.getValueAt(quizRow, 0) : 0;
        Question question = (qId != null)
                ? quizService.getAllQuestions().stream().filter(q -> q.getId() == qId).findFirst().orElse(null)
                : null;
        if (question != null)
            quizId = question.getQuizId();

        JTextField textF = new JTextField(question != null ? question.getQuestionText() : "");
        JTextField optAF = new JTextField(question != null ? question.getOptionA() : "");
        JTextField optBF = new JTextField(question != null ? question.getOptionB() : "");
        JTextField optCF = new JTextField(question != null ? question.getOptionC() : "");
        JTextField optDF = new JTextField(question != null ? question.getOptionD() : "");
        JTextField correctF = new JTextField(question != null ? question.getCorrectAnswer() : "");
        JComboBox<String> diffF = new JComboBox<>(new String[] { "Beginner", "Intermediate", "Expert" });
        if (question != null)
            diffF.setSelectedItem(question.getDifficulty());

        Object[] msg = { "Question:", textF, "Opt A:", optAF, "Opt B:", optBF, "Opt C:", optCF, "Opt D:", optDF,
                "Correct:", correctF, "Difficulty:", diffF };
        int opt = JOptionPane.showConfirmDialog(null, msg, question == null ? "Add Question" : "Edit Question",
                JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            if (question == null) {
                // Using service layer (DIP)
                quizService.createQuestion(new Question(0, textF.getText(), optAF.getText(), optBF.getText(), optCF.getText(),
                                optDF.getText(), correctF.getText(), (String) diffF.getSelectedItem(), quizId));
            } else {
                question.setQuestionText(textF.getText());
                question.setOptionA(optAF.getText());
                question.setOptionB(optBF.getText());
                question.setOptionC(optCF.getText());
                question.setOptionD(optDF.getText());
                question.setCorrectAnswer(correctF.getText());
                question.setDifficulty((String) diffF.getSelectedItem());
                quizService.updateQuestion(question);
            }
            refreshQuestionTable();
        }
    }

    // --- USERS PANEL ---
    private JTable userTable;
    private DefaultTableModel userTableModel;

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Users Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_LIGHT);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = { "ID", "Name", "Email", "Role", "Status" };
        userTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        userTable = new JTable(userTableModel);
        panel.add(new JScrollPane(userTable), BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actionPanel.setBackground(BACKGROUND_COLOR);
        JButton blockBtn = new JButton("Block / Unblock");
        blockBtn.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row != -1) {
                int id = (int) userTableModel.getValueAt(row, 0);
                String currentStatus = (String) userTableModel.getValueAt(row, 4);
                String newStatus = currentStatus.equals("Active") ? "Blocked" : "Active";
                // Using service layer (DIP)
                userService.updateUserStatus(id, newStatus);
                refreshUserTable();
            }
        });
        actionPanel.add(blockBtn);
        panel.add(actionPanel, BorderLayout.SOUTH);

        refreshUserTable();
        return panel;
    }

    /**
     * Refreshes user table using service layer.
     */
    private void refreshUserTable() {
        userTableModel.setRowCount(0);
        // Using service layer (DIP)
        List<User> users = userService.getAllUsers();
        for (User u : users) {
            userTableModel.addRow(new Object[] { u.getId(), u.getFirstName() + " " + u.getLastName(), u.getEmail(),
                    u.getRole(), u.getStatus() });
        }
    }

    // --- RESULTS PANEL ---
    private JTable resultsTable;
    private DefaultTableModel resultsTableModel;

    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Quiz Results");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_LIGHT);
        panel.add(title, BorderLayout.NORTH);

        String[] cols = { "Attempt ID", "User Email", "Quiz Title", "Score", "Total", "Date" };
        resultsTableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        resultsTable = new JTable(resultsTableModel);
        panel.add(new JScrollPane(resultsTable), BorderLayout.CENTER);

        refreshResultsTable();
        return panel;
    }

    /**
     * Refreshes results table using service layer.
     */
    private void refreshResultsTable() {
        resultsTableModel.setRowCount(0);
        // Using service layer (DIP)
        List<Attempt> attempts = attemptService.getAllAttempts();
        for (Attempt a : attempts) {
            resultsTableModel.addRow(new Object[] { a.getId(), a.getUserEmail(), a.getQuizTitle(), a.getScore(),
                    a.getTotalMarks(), a.getAttemptDate() });
        }
    }

    // --- COMPETITION REPORT PANEL ---
    private JTextArea reportArea;

    private JPanel createCompReportPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Competition Report");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(TEXT_LIGHT);
        panel.add(title, BorderLayout.NORTH);

        reportArea = new JTextArea();
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        reportArea.setEditable(false);
        reportArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.putClientProperty(FlatClientProperties.STYLE, "arc:15");
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Refresh Report");
        refreshBtn.addActionListener(e -> refreshCompReport());

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(BACKGROUND_COLOR);
        JTextField searchField = new JTextField(10);
        JButton searchBtn = new JButton("Search Competitor ID");
        searchBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(searchField.getText());
                com.quiz.manager.Manager manager = new com.quiz.manager.Manager();
                com.quiz.model.Competitor c = manager.getCompetitorList().getCompetitors().stream()
                        .filter(comp -> comp.getCompetitorID() == id)
                        .findFirst().orElse(null);
                if (c != null) {
                    JOptionPane.showMessageDialog(this, c.getShortDetails(), "Competitor Found",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Competitor ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        JLabel idLbl = new JLabel("Enter ID: ");
        idLbl.setForeground(TEXT_LIGHT);
        searchPanel.add(idLbl);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);

        panel.add(searchPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshCompReport() {
        com.quiz.manager.Manager manager = new com.quiz.manager.Manager();
        reportArea.setText(manager.generateFullReport());
    }
}
