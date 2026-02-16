package com.quiz.model;

/**
 * Represents a person's name with first, middle, and last name components.
 * <p>
 * This class provides a structured way to handle names in the competition
 * system, with utility methods for formatting full names and generating
 * initials for short displays.
 * </p>
 *
 * @author Quiz Application Team
 * @version 1.0
 * @see Competitor
 */
public class Name {

    /** The person's first/given name */
    private String firstName;

    /** The person's middle name (optional) */
    private String middleName;

    /** The person's last/family name */
    private String lastName;

    /**
     * Constructs a new Name with all name components.
     *
     * @param firstName  The first/given name
     * @param middleName The middle name (can be null or empty)
     * @param lastName   The last/family name
     */
    public Name(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    /**
     * Gets the first name.
     *
     * @return The first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the middle name.
     *
     * @return The middle name, may be null or empty
     */
    public String getMiddleName() {
        return middleName;
    }

    /**
     * Gets the last name.
     *
     * @return The last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the full name as a formatted string.
     * <p>
     * Combines all name components with proper spacing.
     * Middle name is only included if it exists and is not empty.
     * </p>
     *
     * @return The full name (e.g., "John William Doe" or "John Doe")
     */
    public String getFullName() {
        return firstName + (middleName != null && !middleName.isEmpty() ? " " + middleName : "") + " " + lastName;
    }

    /**
     * Gets the initials of the name in uppercase.
     * <p>
     * Takes the first character of each name component that exists
     * and is not empty, then converts to uppercase.
     * </p>
     *
     * @return The initials (e.g., "JWD" for "John William Doe")
     */
    public String getInitials() {
        StringBuilder initials = new StringBuilder();

        // Add first initial if first name exists
        if (firstName != null && !firstName.isEmpty())
            initials.append(firstName.charAt(0));

        // Add middle initial if middle name exists
        if (middleName != null && !middleName.isEmpty())
            initials.append(middleName.charAt(0));

        // Add last initial if last name exists
        if (lastName != null && !lastName.isEmpty())
            initials.append(lastName.charAt(0));

        return initials.toString().toUpperCase();
    }
}
