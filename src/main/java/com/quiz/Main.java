package com.quiz;

import com.formdev.flatlaf.FlatDarkLaf;
import com.quiz.ui.AuthFrame;

import javax.swing.*;
import java.awt.*;

/**
 * Main entry point for the Quiz Application.
 * <p>
 * This class initializes the application's Look and Feel using FlatLaf
 * and configures global UI properties for a consistent modern appearance
 * throughout the application.
 * </p>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @since 2024
 */
public class Main {

    /**
     * Application entry point that configures the UI theme and launches the authentication frame.
     * <p>
     * Sets up the FlatDarkLaf Look and Feel with custom styling properties including:
     * <ul>
     *   <li>Rounded corners for buttons, text fields, and other components</li>
     *   <li>Custom accent colors (green theme)</li>
     *   <li>Modern table styling with proper row heights and selection colors</li>
     *   <li>Consistent font styling using Segoe UI</li>
     * </ul>
     * </p>
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Initialize FlatLaf Dark theme
            UIManager.setLookAndFeel(new FlatDarkLaf());

            // === Component Corner Radius Configuration ===
            // Set rounded corners for all interactive components
            UIManager.put("Button.arc", 15);
            UIManager.put("Component.arc", 15);
            UIManager.put("TextComponent.arc", 15);
            UIManager.put("CheckBox.arc", 15);
            UIManager.put("ProgressBar.arc", 15);

            // === Color Theme Configuration ===
            // Primary accent color (green) for focused elements
            UIManager.put("AccentColor", "#4CAF50");
            UIManager.put("Component.focusColor", "#4CAF50");
            UIManager.put("Component.focusedBorderColor", "#4CAF50");

            // Focus indicator styling
            UIManager.put("Component.focusWidth", 1);
            UIManager.put("Component.innerFocusWidth", 0);

            // === ScrollBar Styling ===
            // Rounded scrollbar thumbs for modern appearance
            UIManager.put("ScrollBar.thumbArc", 999);
            UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));

            // === Table Styling Configuration ===
            // Configure table appearance for better readability
            UIManager.put("Table.rowHeight", 40);
            UIManager.put("Table.showHorizontalLines", true);
            UIManager.put("Table.showVerticalLines", false);
            UIManager.put("Table.intercellSpacing", new Dimension(0, 1));
            UIManager.put("Table.selectionBackground", Color.decode("#E2E8F0"));
            UIManager.put("Table.selectionForeground", Color.BLACK);
            UIManager.put("TableHeader.height", 45);
            UIManager.put("TableHeader.font", new Font("Segoe UI", Font.BOLD, 13));

            // === Font Configuration ===
            // Set consistent font family throughout the application
            Font defaultFont = new Font("Segoe UI", Font.PLAIN, 14);
            UIManager.put("Label.font", defaultFont);
            UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
            UIManager.put("TextField.font", defaultFont);
            UIManager.put("Table.font", defaultFont);

        } catch (Exception e) {
            // Log any Look and Feel initialization errors
            e.printStackTrace();
        }

        // Launch the authentication frame on the Event Dispatch Thread
        // This ensures thread safety for Swing components
        SwingUtilities.invokeLater(() -> {
            new AuthFrame().setVisible(true);
        });
    }
}
