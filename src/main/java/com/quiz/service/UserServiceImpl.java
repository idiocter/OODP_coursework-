package com.quiz.service;

import com.quiz.dao.UserDAO;
import com.quiz.model.User;

import java.util.List;

/**
 * Implementation of UserService interface.
 * <p>
 * This class implements user-related business logic, delegating data
 * access to the injected UserDAO. It demonstrates proper separation
 * of concerns between business logic and data access layers.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Only handles user business logic</li>
 *   <li><b>Open/Closed (OCP)</b> - Implements interface for extensibility</li>
 *   <li><b>Liskov Substitution (LSP)</b> - Can substitute UserService interface</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Depends on UserDAO abstraction</li>
 * </ul>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see UserService
 * @see UserDAO
 */
public class UserServiceImpl implements UserService {

    /** The UserDAO for data access operations */
    private final UserDAO userDAO;

    /**
     * Constructs a UserServiceImpl with the specified UserDAO.
     * <p>
     * Follows Dependency Injection pattern - the DAO is provided
     * rather than created internally.
     * </p>
     *
     * @param userDAO The UserDAO implementation to use
     */
    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Default constructor using DAOFactory.
     * <p>
     * Convenience constructor that uses the factory to get the DAO.
     * </p>
     */
    public UserServiceImpl() {
        this(DAOFactory.getUserDAO());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public User authenticate(String emailOrUsername, String password) {
        // Validate inputs
        if (emailOrUsername == null || emailOrUsername.trim().isEmpty()) {
            return null;
        }
        if (password == null || password.isEmpty()) {
            return null;
        }

        // Delegate to DAO for actual authentication
        return userDAO.login(emailOrUsername, password);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean validateRole(User user, String expectedRole) {
        if (user == null || expectedRole == null) {
            return false;
        }
        return user.getRole().equalsIgnoreCase(expectedRole);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean registerUser(User user) {
        // Validate user object
        if (user == null) {
            return false;
        }
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return false;
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            return false;
        }

        // Delegate to DAO
        return userDAO.register(user);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateUserStatus(int userId, String status) {
        if (userId > 0 && status != null) {
            userDAO.updateStatus(userId, status);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTotalUserCount() {
        return userDAO.getTotalUsersCount();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void updateUserProfile(int userId, String firstName) {
        if (userId > 0 && firstName != null && !firstName.trim().isEmpty()) {
            userDAO.updateUserName(userId, firstName);
        }
    }
}

