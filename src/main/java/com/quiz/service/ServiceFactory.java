package com.quiz.service;

/**
 * Factory class for creating Service layer instances.
 * <p>
 * This class implements the Factory Design Pattern for the service layer,
 * providing centralized creation and management of service instances.
 * It supports the Dependency Inversion Principle by allowing high-level
 * modules to depend on abstractions.
 * </p>
 *
 * <h3>SOLID Principles Applied:</h3>
 * <ul>
 *   <li><b>Single Responsibility (SRP)</b> - Only responsible for creating service instances</li>
 *   <li><b>Open/Closed (OCP)</b> - Can add new services without modifying existing code</li>
 *   <li><b>Dependency Inversion (DIP)</b> - Provides abstraction for service creation</li>
 * </ul>
 *
 * <h3>Usage Example:</h3>
 * <pre>
 * // Get service instances through factory
 * UserService userService = ServiceFactory.getUserService();
 * QuizService quizService = ServiceFactory.getQuizService();
 * AttemptService attemptService = ServiceFactory.getAttemptService();
 * </pre>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @since 2024
 */
public class ServiceFactory {

    // Singleton service instances
    private static UserService userService;
    private static QuizService quizService;
    private static AttemptService attemptService;

    /**
     * Private constructor to prevent instantiation.
     */
    private ServiceFactory() {
        // Prevent instantiation
    }

    /**
     * Gets or creates a UserService instance.
     *
     * @return The UserService implementation instance
     */
    public static synchronized UserService getUserService() {
        if (userService == null) {
            userService = new UserServiceImpl();
        }
        return userService;
    }

    /**
     * Gets or creates a QuizService instance.
     *
     * @return The QuizService implementation instance
     */
    public static synchronized QuizService getQuizService() {
        if (quizService == null) {
            quizService = new QuizServiceImpl();
        }
        return quizService;
    }

    /**
     * Gets or creates an AttemptService instance.
     *
     * @return The AttemptService implementation instance
     */
    public static synchronized AttemptService getAttemptService() {
        if (attemptService == null) {
            attemptService = new AttemptServiceImpl();
        }
        return attemptService;
    }

    /**
     * Resets all service instances.
     * <p>
     * Useful for testing purposes.
     * </p>
     */
    public static synchronized void resetAll() {
        userService = null;
        quizService = null;
        attemptService = null;
    }

    /**
     * Sets a custom UserService implementation.
     *
     * @param service The UserService implementation to use
     */
    public static synchronized void setUserService(UserService service) {
        userService = service;
    }

    /**
     * Sets a custom QuizService implementation.
     *
     * @param service The QuizService implementation to use
     */
    public static synchronized void setQuizService(QuizService service) {
        quizService = service;
    }

    /**
     * Sets a custom AttemptService implementation.
     *
     * @param service The AttemptService implementation to use
     */
    public static synchronized void setAttemptService(AttemptService service) {
        attemptService = service;
    }
}

