package com.quiz.model;

/**
 * Represents a user in the Quiz Application system.
 * <p>
 * This class encapsulates all user-related information including authentication
 * credentials, personal details, and account status. Users can have different
 * roles (USER or ADMIN) which determine their access permissions.
 * </p>
 *
 * <h3>User Roles:</h3>
 * <ul>
 *   <li><b>USER</b> - Can take quizzes, view leaderboards, and manage their profile</li>
 *   <li><b>ADMIN</b> - Can manage quizzes, questions, users, and view reports</li>
 * </ul>
 *
 * <h3>Account Status:</h3>
 * <ul>
 *   <li><b>Active</b> - User can log in and use the system</li>
 *   <li><b>Blocked</b> - User is prevented from logging in</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see com.quiz.dao.UserDAO
 */
public class User {

    /** Unique identifier for the user in the database */
    private int id;

    /** Username used for authentication (can also be email) */
    private String username;

    /** User's password (stored as plain text - should be hashed in production) */
    private String password;

    /** User's role determining access permissions (USER or ADMIN) */
    private String role;

    /** User's first name for display purposes */
    private String firstName;

    /** User's last name for display purposes */
    private String lastName;

    /** User's email address used for identification and contact */
    private String email;

    /** Account status (Active or Blocked) */
    private String status;

    /**
     * Constructs a basic User with minimal required fields.
     * <p>
     * Creates a user with default values: firstName, lastName, and email set to null,
     * and status set to "Active".
     * </p>
     *
     * @param id       The unique identifier for the user
     * @param username The username for authentication
     * @param password The user's password
     * @param role     The user's role (USER or ADMIN)
     */
    public User(int id, String username, String password, String role) {
        this(id, username, password, role, null, null, null, "Active");
    }

    /**
     * Constructs a User with personal details but default Active status.
     *
     * @param id        The unique identifier for the user
     * @param username  The username for authentication
     * @param password  The user's password
     * @param role      The user's role (USER or ADMIN)
     * @param firstName The user's first name
     * @param lastName  The user's last name
     * @param email     The user's email address
     */
    public User(int id, String username, String password, String role, String firstName, String lastName,
            String email) {
        this(id, username, password, role, firstName, lastName, email, "Active");
    }

    /**
     * Constructs a fully specified User with all fields.
     * <p>
     * This is the primary constructor that initializes all user attributes.
     * </p>
     *
     * @param id        The unique identifier for the user
     * @param username  The username for authentication
     * @param password  The user's password
     * @param role      The user's role (USER or ADMIN)
     * @param firstName The user's first name
     * @param lastName  The user's last name
     * @param email     The user's email address
     * @param status    The account status (Active or Blocked)
     */
    public User(int id, String username, String password, String role, String firstName, String lastName, String email,
            String status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
    }

    /**
     * Gets the unique identifier of the user.
     *
     * @return The user's ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the username used for authentication.
     *
     * @return The username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the user's password.
     *
     * @return The password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Gets the user's role.
     *
     * @return The role (USER or ADMIN)
     */
    public String getRole() {
        return role;
    }

    /**
     * Gets the user's first name.
     *
     * @return The first name, may be null
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the user's last name.
     *
     * @return The last name, may be null
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the user's email address.
     *
     * @return The email address, may be null
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the account status.
     *
     * @return The status (Active or Blocked)
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the account status.
     * <p>
     * Used by administrators to block or unblock user accounts.
     * </p>
     *
     * @param status The new status (Active or Blocked)
     */
    public void setStatus(String status) {
        this.status = status;
    }
}
