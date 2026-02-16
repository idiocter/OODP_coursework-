package com.quiz.ui;

import com.quiz.model.User;
import com.quiz.service.ServiceFactory;
import com.quiz.service.UserService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * A standalone signup form for new user registration.
 * <p>
 * This form provides a simple card-based registration interface where
 * new users can create accounts by providing a username, password, and
 * selecting their role (USER or ADMIN).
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
 *   <li>Dark themed card design matching the LoginForm</li>
 *   <li>Username, password, and role selection</li>
 *   <li>Input validation for empty fields</li>
 *   <li>Duplicate username detection</li>
 *   <li>Link back to the login form</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see LoginForm
 * @see AuthFrame
 */
public class SignupForm extends JFrame {

    private static final Color PRIMARY_COLOR = Color.decode("#4CAF50");
    private static final Color BACKGROUND_COLOR = Color.decode("#1A1F26");
    private static final Color CARD_COLOR = Color.decode("#2D3436");
    private static final String FONT_NAME = "SansSerif";

    /** Username input field */
    private final JTextField usernameField;

    /** Password input field */
    private final JPasswordField passwordField;

    /** Role selection dropdown */
    private final JComboBox<String> roleComboBox;

    /** Service layer dependency (DIP) */
    private final UserService userService;

    /**
     * Constructs a SignupForm with service layer dependency injection.
     */
    public SignupForm() {
        // Dependency Injection via ServiceFactory (DIP)
        userService = ServiceFactory.getUserService();

        setTitle("Quiz Pro - Join Now");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(CARD_COLOR);
        card.setPreferredSize(new Dimension(320, 480));
        card.putClientProperty(com.formdev.flatlaf.FlatClientProperties.STYLE, "arc:30");
        card.setBorder(new javax.swing.border.EmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1;

        // Header
        JLabel title = new JLabel("CREATE ACCOUNT", SwingConstants.CENTER);
        title.setFont(new Font(FONT_NAME, Font.BOLD, 22));
        title.setForeground(PRIMARY_COLOR);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 10, 0);
        card.add(title, gbc);

        JLabel subtitle = new JLabel("Join the community today!", SwingConstants.CENTER);
        subtitle.setFont(new Font(FONT_NAME, Font.PLAIN, 13));
        subtitle.setForeground(Color.LIGHT_GRAY);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        card.add(subtitle, gbc);

        // Username
        JLabel uLbl = new JLabel("Username");
        uLbl.setForeground(Color.LIGHT_GRAY);
        uLbl.setFont(new Font(FONT_NAME, Font.BOLD, 12));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 5, 0);
        card.add(uLbl, gbc);

        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(0, 38));
        usernameField.setBackground(BACKGROUND_COLOR);
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(usernameField, gbc);

        // Password
        JLabel pLbl = new JLabel("Password");
        pLbl.setForeground(Color.LIGHT_GRAY);
        pLbl.setFont(new Font(FONT_NAME, Font.BOLD, 12));
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 5, 0);
        card.add(pLbl, gbc);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(0, 38));
        passwordField.setBackground(BACKGROUND_COLOR);
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(passwordField, gbc);

        // Role
        JLabel rLbl = new JLabel("Select Role");
        rLbl.setForeground(Color.LIGHT_GRAY);
        rLbl.setFont(new Font(FONT_NAME, Font.BOLD, 12));
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 5, 0);
        card.add(rLbl, gbc);

        String[] roles = { "USER", "ADMIN" };
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setPreferredSize(new Dimension(0, 38));
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 25, 0);
        card.add(roleComboBox, gbc);

        // Signup Button (local variable - not needed as field)
        JButton signupButton = new JButton("Create Account");
        signupButton.setPreferredSize(new Dimension(0, 45));
        signupButton.setBackground(PRIMARY_COLOR);
        signupButton.setForeground(Color.WHITE);
        signupButton.setFont(new Font(FONT_NAME, Font.BOLD, 14));
        signupButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupButton.putClientProperty("JButton.buttonArc", 12);
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 15, 0);
        card.add(signupButton, gbc);

        // Back Link (local variable - not needed as field)
        JButton backButton = new JButton("Already have an account? Login");
        backButton.setContentAreaFilled(false);
        backButton.setBorderPainted(false);
        backButton.setForeground(PRIMARY_COLOR);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(backButton, gbc);

        mainPanel.add(card);
        add(mainPanel);

        signupButton.addActionListener(this::handleSignup);
        backButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
    }

    /**
     * Handles user registration using service layer.
     * Demonstrates DIP - delegates registration to UserService.
     */
    private void handleSignup(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String role = (String) roleComboBox.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User newUser = new User(0, username, password, role);
        // Using service layer for registration (DIP)
        if (userService.registerUser(newUser)) {
            JOptionPane.showMessageDialog(this, "Registration Successful!");
            dispose();
            new LoginForm().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Registration Failed. Username might be taken.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
