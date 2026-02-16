package com.quiz.manager;

import com.quiz.db.DatabaseConnection;
import com.quiz.model.Competitor;
import com.quiz.model.CompetitorList;
import com.quiz.model.Name;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Manager class for competitor data and competition report generation.
 * <p>
 * This class acts as a facade for competitor-related operations, loading
 * competitor data from the database and generating formatted reports for
 * administrative review.
 * </p>
 *
 * <h3>Design Patterns Used:</h3>
 * <ul>
 *   <li><b>Facade Pattern</b> - Provides simplified interface for competitor operations</li>
 *   <li><b>Composition</b> - Manages a CompetitorList internally</li>
 * </ul>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility</b> - Handles only competitor management and reporting</li>
 *   <li><b>Dependency Inversion</b> - Depends on DatabaseConnection abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see Competitor
 * @see CompetitorList
 */
public class Manager {

    /** The list of all competitors loaded from the database */
    private CompetitorList competitorList;

    /**
     * Constructs a new Manager and loads competitors from the database.
     * <p>
     * Initializes the competitor list and immediately populates it
     * with data from the competitors table.
     * </p>
     */
    public Manager() {
        this.competitorList = new CompetitorList();
        loadCompetitorsFromDB();
    }

    /**
     * Loads all competitors from the database.
     * <p>
     * Retrieves competitor records including name components, level,
     * country, and all five score columns. Creates Competitor objects
     * and adds them to the internal list.
     * </p>
     */
    private void loadCompetitorsFromDB() {
        String sql = "SELECT * FROM competitors";
        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                // Create Name object from database columns
                Name name = new Name(
                        rs.getString("first_name"),
                        rs.getString("middle_name"),
                        rs.getString("last_name"));

                // Load all five score columns into array
                int[] scores = {
                        rs.getInt("score1"),
                        rs.getInt("score2"),
                        rs.getInt("score3"),
                        rs.getInt("score4"),
                        rs.getInt("score5")
                };

                // Create and add competitor to the list
                Competitor c = new Competitor(
                        rs.getInt("id"),
                        name,
                        rs.getString("level"),
                        rs.getString("country"),
                        scores);
                competitorList.addCompetitor(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Generates a comprehensive competition report.
     * <p>
     * Creates a formatted table showing all competitors with their
     * ID, name, level, individual scores, and calculated overall score.
     * Also includes statistical summary from CompetitorList.
     * </p>
     *
     * @return A formatted string containing the full competition report
     */
    public String generateFullReport() {
        StringBuilder sb = new StringBuilder();

        // Report header
        sb.append(String.format("%-5s %-15s %-15s %-20s %-7s\n",
                "ID", "Name", "Level", "Scores", "Overall"));
        sb.append("---------------------------------------------------------------------------\n");

        // Competitor rows
        for (Competitor c : competitorList.getCompetitors()) {
            // Build scores string
            StringBuilder scoresStr = new StringBuilder();
            for (int s : c.getScoreArray())
                scoresStr.append(s).append(" ");

            // Add formatted row
            sb.append(String.format("%-5d %-15s %-15s %-20s %-7.1f\n",
                    c.getCompetitorID(),
                    c.getName().getFullName(),
                    c.getLevel(),
                    scoresStr.toString().trim(),
                    c.getOverallScore()));
        }

        // Add statistical summary
        sb.append("\n");
        sb.append(competitorList.getStatisticsReport());

        return sb.toString();
    }

    /**
     * Gets the internal competitor list.
     * <p>
     * Provides access to the CompetitorList for additional operations
     * like searching for specific competitors.
     * </p>
     *
     * @return The CompetitorList containing all loaded competitors
     */
    public CompetitorList getCompetitorList() {
        return competitorList;
    }
}
