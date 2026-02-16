package com.quiz.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.quiz.dao.UserDAO;
import com.quiz.dao.UserDAOImpl;
import com.quiz.model.User;
import com.quiz.service.ServiceFactory;
import com.quiz.service.UserService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.regex.Pattern;

/**
 * Authentication frame providing login and signup functionality.
 * <p>
 * This frame features a modern dual-panel design with a sliding animation
 * between login and signup forms. It supports role-based authentication
 * (USER/ADMIN) and includes input validation for email format.
 * </p>
 *
 * <h3>Features:</h3>
 * <ul>
 *   <li>Animated sliding transition between login and signup</li>
 *   <li>Role selection for User or Admin login</li>
 *   <li>Email validation for signup</li>
 *   <li>Responsive error messaging</li>
 *   <li>Image banner with gradient fallback</li>
 * </ul>
 *
 * <h3>Design Patterns:</h3>
 * <ul>
 *   <li><b>Composition</b> - Contains LoginPanel and SignupPanel components</li>
 *   <li><b>Observer</b> - Uses ActionListeners for UI events</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see LoginPanel
 * @see SignupPanel
 * @see UserDashboard
 * @see AdminDashboard
 */
public class AuthFrame extends JFrame {
    private JPanel mainContainer;
    private SlidingContainerPanel slidingContainer;
    private LoginPanel loginPanel;
    private SignupPanel signupPanel;
    // === Service Layer Dependency (DIP) ===
    private final UserService userService;

    private static final Color PRIMARY_COLOR = Color.decode("#4CAF50");
    private static final Color DARK_BG = Color.decode("#1A1F26");
    private static final Color OFF_WHITE = Color.decode("#F5F5F5");
    private static final Color TEXT_COLOR = Color.decode("#1E293B");
    private static final Color SECONDARY_COLOR = Color.decode("#A0A0A0");

    /**
     * Constructs AuthFrame with service layer dependency injection.
     */
    public AuthFrame() {
        // Dependency Injection via ServiceFactory (DIP)
        userService = ServiceFactory.getUserService();

        setTitle("Authentication");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        setBackground(OFF_WHITE);

        mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(OFF_WHITE);

        // Left Side: Image Banner
        JPanel leftPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon banner = new ImageIcon(getClass().getResource("/images/login_banner.png"));
                if (banner.getImage() != null) {
                    g.drawImage(banner.getImage(), 0, 0, getWidth(), getHeight(), this);
                } else {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    GradientPaint gp = new GradientPaint(0, 0, DARK_BG, 0, getHeight(), DARK_BG.darker());
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        leftPanel.setPreferredSize(new Dimension(350, 600));

        // Sliding Container on the right
        JPanel rightContainer = new JPanel(null);
        rightContainer.setBackground(OFF_WHITE);

        loginPanel = new LoginPanel();
        loginPanel.setBounds(0, 0, 450, 600);

        signupPanel = new SignupPanel();
        signupPanel.setBounds(450, 0, 450, 600);

        slidingContainer = new SlidingContainerPanel();
        slidingContainer.setLayout(null);
        slidingContainer.setBounds(0, 0, 900, 600);
        slidingContainer.add(loginPanel);
        slidingContainer.add(signupPanel);

        rightContainer.add(slidingContainer);

        mainContainer.add(leftPanel, BorderLayout.WEST);
        mainContainer.add(rightContainer, BorderLayout.CENTER);
        add(mainContainer);
    }

    private void switchToSignup() {
        slidingContainer.slide(true);
    }

    private void switchToLogin() {
        slidingContainer.slide(false);
    }

    class SlidingContainerPanel extends JPanel {
        private Timer timer;
        private int targetX = 0;
        private static final int ANIMATION_DURATION = 500;
        private static final int FRAME_RATE = 60;
        private long startTime;
        private int startX;

        public void slide(boolean toSignup) {
            targetX = toSignup ? -450 : 0;
            startX = getX();
            startTime = System.currentTimeMillis();
            if (timer != null && timer.isRunning())
                return;

            timer = new Timer(1000 / FRAME_RATE, e -> {
                long now = System.currentTimeMillis();
                float progress = (float) (now - startTime) / ANIMATION_DURATION;
                if (progress >= 1.0f) {
                    progress = 1.0f;
                    timer.stop();
                }

                // Ease out cubic
                float ease = 1 - (float) Math.pow(1 - progress, 3);
                int currentX = (int) (startX + (targetX - startX) * ease);
                setLocation(currentX, 0);
                revalidate();
                repaint();
            });
            timer.start();
        }
    }

    class LoginPanel extends JPanel {
        private JTextField emailField;
        private JPasswordField passwordField;
        private JRadioButton userRadio, adminRadio;
        private JLabel errorLabel;

        public LoginPanel() {
            setLayout(new GridBagLayout());
            setBackground(OFF_WHITE);
            setBorder(new EmptyBorder(40, 40, 40, 40));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridx = 0;
            gbc.weightx = 1;

            // Logo
            try {
                ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/app_logo.png"));
                Image scaledLogo = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
                gbc.gridy = 0;
                gbc.insets = new Insets(0, 0, 10, 0);
                add(logoLabel, gbc);
            } catch (Exception e) {
                // Fallback title
                JLabel title = new JLabel("Login");
                title.setFont(new Font("Segoe UI", Font.BOLD, 32));
                title.setForeground(PRIMARY_COLOR);
                gbc.gridy = 0;
                gbc.insets = new Insets(0, 0, 10, 0);
                add(title, gbc);
            }

            JLabel subtitle = new JLabel("Please enter your details");
            subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            subtitle.setForeground(SECONDARY_COLOR);
            gbc.gridy = 1;
            gbc.insets = new Insets(0, 0, 40, 0);
            add(subtitle, gbc);

            // Email
            addLabel(this, "Email Address", gbc, 2);
            emailField = new JTextField();
            emailField.setPreferredSize(new Dimension(0, 40));
            emailField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "example@mail.com");
            emailField.putClientProperty(FlatClientProperties.STYLE, "arc:12");
            gbc.gridy = 3;
            gbc.insets = new Insets(0, 0, 20, 0);
            add(emailField, gbc);

            // Password
            addLabel(this, "Password", gbc, 4);
            passwordField = new JPasswordField();
            passwordField.setPreferredSize(new Dimension(0, 40));
            passwordField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "••••••••");
            passwordField.putClientProperty(FlatClientProperties.STYLE, "arc:12; showRevealButton:true");
            gbc.gridy = 5;
            gbc.insets = new Insets(0, 0, 20, 0);
            add(passwordField, gbc);

            // Role Selection
            addLabel(this, "Role", gbc, 6);
            JPanel rolePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            rolePanel.setBackground(OFF_WHITE);
            userRadio = new JRadioButton("User");
            adminRadio = new JRadioButton("Admin");
            userRadio.setBackground(OFF_WHITE);
            adminRadio.setBackground(OFF_WHITE);
            ButtonGroup roleGroup = new ButtonGroup();
            roleGroup.add(userRadio);
            roleGroup.add(adminRadio);
            rolePanel.add(userRadio);
            rolePanel.add(Box.createHorizontalStrut(20));
            rolePanel.add(adminRadio);
            gbc.gridy = 7;
            gbc.insets = new Insets(0, 0, 10, 0);
            add(rolePanel, gbc);

            // Error Label
            errorLabel = new JLabel(" ");
            errorLabel.setForeground(Color.RED);
            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            gbc.gridy = 8;
            gbc.insets = new Insets(0, 0, 10, 0);
            add(errorLabel, gbc);

            // Login Button
            JButton loginBtn = new JButton("Login");
            loginBtn.setBackground(PRIMARY_COLOR);
            loginBtn.setForeground(Color.WHITE);
            loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
            loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            loginBtn.putClientProperty(FlatClientProperties.STYLE, "arc:15");
            loginBtn.addActionListener(e -> handleLogin());
            gbc.gridy = 9;
            gbc.insets = new Insets(10, 0, 20, 0);
            add(loginBtn, gbc);

            // Switch to Signup
            JLabel signupLabel = new JLabel("Don't have an account? Sign Up");
            signupLabel.setHorizontalAlignment(SwingConstants.CENTER);
            signupLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            signupLabel.setForeground(SECONDARY_COLOR);
            signupLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    switchToSignup();
                }
            });
            gbc.gridy = 10;
            add(signupLabel, gbc);
        }

        /**
         * Handles login authentication using service layer.
         * Demonstrates DIP - delegates authentication to UserService.
         */
        private void handleLogin() {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String role = userRadio.isSelected() ? "USER" : (adminRadio.isSelected() ? "ADMIN" : null);

            errorLabel.setText(" ");

            if (email.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Email and Password are required");
                return;
            }

            if (role == null) {
                errorLabel.setText("Please select a role");
                return;
            }

            // Using service layer for authentication (DIP)
            User user = userService.authenticate(email, password);
            if (user != null) {
                if (!userService.validateRole(user, role)) {
                    errorLabel.setText("Invalid role for this user");
                    return;
                }
                dispose();
                if (user.getRole().equalsIgnoreCase("ADMIN")) {
                    new AdminDashboard(user).setVisible(true);
                } else {
                    new UserDashboard(user).setVisible(true);
                }
            } else {
                errorLabel.setText("Invalid email or password");
            }
        }
    }

    class SignupPanel extends JPanel {
        private JTextField firstNameField, emailField;
        private JPasswordField passwordField;
        private JLabel errorLabel;

        public SignupPanel() {
            setLayout(new GridBagLayout());
            setBackground(OFF_WHITE);
            setBorder(new EmptyBorder(40, 40, 40, 40));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridx = 0;
            gbc.weightx = 1;

            // Logo
            try {
                ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/app_logo.png"));
                Image scaledLogo = logoIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
                gbc.gridy = 0;
                gbc.insets = new Insets(0, 0, 10, 0);
                add(logoLabel, gbc);
            } catch (Exception e) {
                // Fallback title
                JLabel title = new JLabel("Sign Up");
                title.setFont(new Font("Segoe UI", Font.BOLD, 32));
                title.setForeground(PRIMARY_COLOR);
                gbc.gridy = 0;
                gbc.insets = new Insets(0, 0, 10, 0);
                add(title, gbc);
            }

            JLabel subtitle = new JLabel("Create a new account");
            subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            subtitle.setForeground(SECONDARY_COLOR);
            gbc.gridy = 1;
            gbc.insets = new Insets(0, 0, 40, 0);
            add(subtitle, gbc);

            // First Name
            addLabel(this, "First Name", gbc, 2);
            firstNameField = new JTextField();
            firstNameField.setPreferredSize(new Dimension(0, 40));
            firstNameField.putClientProperty(FlatClientProperties.STYLE, "arc:12");
            gbc.gridy = 3;
            gbc.insets = new Insets(0, 0, 20, 0);
            add(firstNameField, gbc);

            // Email
            addLabel(this, "Email Address", gbc, 4);
            emailField = new JTextField();
            emailField.setPreferredSize(new Dimension(0, 40));
            emailField.putClientProperty(FlatClientProperties.STYLE, "arc:12");
            gbc.gridy = 5;
            gbc.insets = new Insets(0, 0, 20, 0);
            add(emailField, gbc);

            // Password
            addLabel(this, "Password", gbc, 6);
            passwordField = new JPasswordField();
            passwordField.setPreferredSize(new Dimension(0, 40));
            passwordField.putClientProperty(FlatClientProperties.STYLE, "arc:12; showRevealButton:true");
            gbc.gridy = 7;
            gbc.insets = new Insets(0, 0, 20, 0);
            add(passwordField, gbc);

            // Role (Display only as per requirements)
            addLabel(this, "Role", gbc, 8);
            JTextField roleDisplay = new JTextField("User");
            roleDisplay.setEditable(false);
            roleDisplay.setEnabled(false);
            roleDisplay.putClientProperty(FlatClientProperties.STYLE, "arc:12");
            gbc.gridy = 9;
            gbc.insets = new Insets(0, 0, 10, 0);
            add(roleDisplay, gbc);

            // Error Label
            errorLabel = new JLabel(" ");
            errorLabel.setForeground(Color.RED);
            errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            gbc.gridy = 10;
            gbc.insets = new Insets(0, 0, 10, 0);
            add(errorLabel, gbc);

            // Signup Button
            JButton signupBtn = new JButton("Create Account");
            signupBtn.setBackground(PRIMARY_COLOR);
            signupBtn.setForeground(Color.WHITE);
            signupBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
            signupBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            signupBtn.putClientProperty(FlatClientProperties.STYLE, "arc:12");
            signupBtn.addActionListener(e -> handleSignup());
            gbc.gridy = 11;
            gbc.insets = new Insets(10, 0, 20, 0);
            add(signupBtn, gbc);

            // Switch to Login
            JLabel loginLabel = new JLabel("Already have an account? Login");
            loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
            loginLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            loginLabel.setForeground(PRIMARY_COLOR);
            loginLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    switchToLogin();
                }
            });
            gbc.gridy = 12;
            add(loginLabel, gbc);
        }

        /**
         * Handles user registration using service layer.
         * Demonstrates DIP - delegates registration to UserService.
         */
        private void handleSignup() {
            String firstName = firstNameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            errorLabel.setText(" ");

            if (firstName.isEmpty() || email.isEmpty() || password.isEmpty()) {
                errorLabel.setText("All fields are required");
                return;
            }

            if (!isValidEmail(email)) {
                errorLabel.setText("Invalid email format");
                return;
            }

            User user = new User(0, email, password, "USER", firstName, "", email);

            // Using service layer for registration (DIP)
            if (userService.registerUser(user)) {
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                switchToLogin();
            } else {
                errorLabel.setText("Registration failed. Email might already exist.");
            }
        }

        private boolean isValidEmail(String email) {
            String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
            return Pattern.compile(emailRegex).matcher(email).matches();
        }
    }

    private void addLabel(Container container, String text, GridBagConstraints gbc, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_COLOR);
        gbc.gridy = y;
        gbc.insets = new Insets(0, 0, 5, 0);
        container.add(label, gbc);
    }
}
