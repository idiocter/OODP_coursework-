package com.quiz.auth;

import com.quiz.dao.UserDAO;
import com.quiz.dao.UserDAOImpl;
import com.quiz.model.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest {
    private UserDAO userDAO = new UserDAOImpl();

    @Test
    public void testAdminLogin() {
        User user = userDAO.login("admin", "admin123");
        assertThat(user).isNotNull();
        assertThat(user.getRole()).isEqualTo("ADMIN");
    }

    @Test
    public void testInvalidLogin() {
        User user = userDAO.login("wrong", "pass");
        assertThat(user).isNull();
    }
}
