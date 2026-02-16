package com.quiz.dao;

import com.quiz.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class QuestionDAOTest {
    private QuestionDAO questionDAO;

    @BeforeEach
    public void setUp() {
        // Use a test database or just the default one for now
        // In a real scenario, we might want to use an in-memory database
        questionDAO = new QuestionDAOImpl();
    }

    @Test
    public void testAddAndRetrieveQuestions() {
        String uniqueQuestion = "Test Question " + System.currentTimeMillis();
        // Use quiz_id 1 which is created in db_init.sql
        Question q = new Question(0, uniqueQuestion, "3", "4", "5", "6", "4", "Beginner", 1);
        questionDAO.addQuestion(q);

        List<Question> questions = questionDAO.getAllQuestions();
        boolean found = false;
        for (Question question : questions) {
            if (question.getQuestionText().equals(uniqueQuestion)) {
                found = true;
                assertThat(question.getCorrectAnswer()).isEqualTo("4");
                break;
            }
        }
        assertThat(found).isTrue();
    }
}
