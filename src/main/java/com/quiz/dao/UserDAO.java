package com.quiz.dao;

import com.quiz.model.User;

import java.util.List;

/**
 * Data Access Object interface for User entity operations.
 * <p>
 * Defines the contract for all user-related database operations including
 * authentication, registration, and user management. Implementations of
 * this interface handle the actual database communication.
 * </p>
 *
 * <h3>Design Pattern:</h3>
 * <p>
 * This interface follows the DAO (Data Access Object) pattern, which separates
 * the data persistence logic from the business logic, promoting loose coupling
 * and easier testing.
 * </p>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see UserDAOImpl
 * @see User
 */
public interface UserDAO {

    /**
     * Authenticates a user with email/username and password.
     * <p>
     * Verifies credentials and returns the User object if authentication
     * is successful and the account is active.
     * </p>
     *
     * @param emailOrUsername The user's email address or username
     * @param password        The user's password
     * @return The authenticated User object, or null if authentication fails
     */
    User login(String emailOrUsername, String password);

    /**
     * Registers a new user in the system.
     * <p>
     * Creates a new user account with the provided details. The user
     * is automatically set to "Active" status upon registration.
     * </p>
     *
     * @param user The User object containing registration details
     * @return true if registration was successful, false otherwise
     */
    boolean register(User user);

    /**
     * Retrieves all users from the database.
     * <p>
     * Returns a complete list of all registered users for
     * administrative purposes.
     * </p>
     *
     * @return A List of all User objects
     */
    List<User> getAllUsers();

    /**
     * Updates the status of a user account.
     * <p>
     * Used by administrators to block or unblock user accounts.
     * </p>
     *
     * @param userId The ID of the user to update
     * @param status The new status ("Active" or "Blocked")
     */
    void updateStatus(int userId, String status);

    /**
     * Gets the total count of registered users.
     * <p>
     * Used for dashboard statistics and reporting.
     * </p>
     *
     * @return The total number of users in the system
     */
    int getTotalUsersCount();

    /**
     * Updates a user's first name.
     * <p>
     * Allows users to modify their profile information.
     * </p>
     *
     * @param userId    The ID of the user to update
     * @param firstName The new first name
     */
    void updateUserName(int userId, String firstName);
}
