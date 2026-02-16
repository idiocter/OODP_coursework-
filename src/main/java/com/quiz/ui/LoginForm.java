package com.quiz.ui;

import com.quiz.model.User;
import com.quiz.service.ServiceFactory;
import com.quiz.service.UserService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Standalone login form for user authentication.
 * <p>
 * This form provides a simple card-based login interface with username/password
 * fields. It authenticates users and redirects to the appropriate dashboard
 * based on their role (USER or ADMIN).
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - UI presentation only</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Uses UserService abstraction</li>
 * </ul>
 *
 * <h3>Features:</h3>
 * <ul>
 *   <li>Dark themed card design</li>
 *   <li>Username and password input</li>
 *   <li>Role-based dashboard redirection</li>
 *   <li>Link to signup form for new users</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see SignupForm
 * @see UserDashboard
 * @see AdminDashboard
 */
public class LoginForm extends JFrame {
    private static final Color PRIMARY_COLOR = Color.decode("#4CAF50");
    private static final Color BACKGROUND_COLOR = Color.decode("#1A1F26");
    private static final Color CARD_COLOR = Color.decode("#2D3436");

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton signupButton;

    // Service layer dependency (DIP)
    private final UserService userService;

    /**
     * Constructs LoginForm with service layer dependency injection.
     */
    public LoginForm() {
        // Dependency Injection via ServiceFactory (DIP)
        userService = ServiceFactory.getUserService();

        setTitle("Quiz Pro - Login");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(CARD_COLOR);
        card.setPreferredSize(new Dimension(320, 400));
        card.putClientProperty(java.lang.Object.class.cast(com.formdev.flatlaf.FlatClientProperties.STYLE), "arc:30");
        card.setBorder(new javax.swing.border.EmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1;

        // Header
        JLabel title = new JLabel("QUIZ PRO", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(PRIMARY_COLOR);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("Welcome back!", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.LIGHT_GRAY);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 40, 0);
        card.add(subtitle, gbc);

        // Username
        JLabel uLbl = new JLabel("Username");
        uLbl.setForeground(Color.LIGHT_GRAY);
        uLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 5, 0);
        card.add(uLbl, gbc);

        usernameField = new JTextField();
        usernameField.setName("usernameField");
        usernameField.setPreferredSize(new Dimension(0, 40));
        usernameField.setBackground(BACKGROUND_COLOR);
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(usernameField, gbc);

        // Password
        JLabel pLbl = new JLabel("Password");
        pLbl.setForeground(Color.LIGHT_GRAY);
        pLbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 5, 0);
        card.add(pLbl, gbc);

        passwordField = new JPasswordField();
        passwordField.setName("passwordField");
        passwordField.setPreferredSize(new Dimension(0, 40));
        passwordField.setBackground(BACKGROUND_COLOR);
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 30, 0);
        card.add(passwordField, gbc);

        // Login Button
        loginButton = new JButton("📊  Login");
        loginButton.setName("loginButton");
        loginButton.setPreferredSize(new Dimension(0, 45));
        loginButton.setBackground(PRIMARY_COLOR);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.putClientProperty("JButton.buttonArc", 12);
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(loginButton, gbc);

        // Signup Link
        signupButton = new JButton("No account? Sign up now");
        signupButton.setName("signupButton");
        signupButton.setContentAreaFilled(false);
        signupButton.setBorderPainted(false);
        signupButton.setForeground(PRIMARY_COLOR);
        signupButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(signupButton, gbc);

        mainPanel.add(card);
        add(mainPanel);

        loginButton.addActionListener(this::handleLogin);
        signupButton.addActionListener(e -> {
            dispose();
            new SignupForm().setVisible(true);
        });
    }

    /**
     * Handles user login using service layer.
     * Demonstrates DIP - delegates authentication to UserService.
     */
    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Using service layer for authentication (DIP)
        User user = userService.authenticate(username, password);

        if (user != null) {
            dispose();
            if (user.getRole().equals("ADMIN")) {
                new AdminDashboard(user).setVisible(true);
            } else {
                new UserDashboard(user).setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
