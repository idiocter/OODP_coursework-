package com.quiz.service;

import com.quiz.dao.UserDAO;
import com.quiz.model.User;

import java.util.List;

/**
 * Service interface for user-related business operations.
 * <p>
 * This interface defines the contract for user business logic, separating
 * it from data access concerns. It follows the Service Layer pattern and
 * supports SOLID principles.
 * </p>
 *
 * <h3>SOLID Principles:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Only handles user business logic</li>
 *   <li><b>Interface Segregation (ISP)</b> - Focused interface for user operations</li>
 *   <li><b>Dependency Inversion (DIP)</b> - High-level modules depend on this abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see UserServiceImpl
 */
public interface UserService {

    /**
     * Authenticates a user with email/username and password.
     *
     * @param emailOrUsername The user's email or username
     * @param password The user's password
     * @return The authenticated User, or null if authentication fails
     */
    User authenticate(String emailOrUsername, String password);

    /**
     * Validates user role matches expected role.
     *
     * @param user The user to validate
     * @param expectedRole The expected role (USER or ADMIN)
     * @return true if role matches, false otherwise
     */
    boolean validateRole(User user, String expectedRole);

    /**
     * Registers a new user in the system.
     *
     * @param user The user to register
     * @return true if registration successful, false otherwise
     */
    boolean registerUser(User user);

    /**
     * Gets all users in the system.
     *
     * @return List of all users
     */
    List<User> getAllUsers();

    /**
     * Updates a user's account status.
     *
     * @param userId The user ID
     * @param status The new status
     */
    void updateUserStatus(int userId, String status);

    /**
     * Gets the total count of users.
     *
     * @return Total user count
     */
    int getTotalUserCount();

    /**
     * Updates a user's profile name.
     *
     * @param userId The user ID
     * @param firstName The new first name
     */
    void updateUserProfile(int userId, String firstName);
}

