package com.example.demo.repository;

import com.example.demo.model.QuizQuestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class QuizRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<QuizQuestion> findAllQuestions() {
        String sql = "SELECT * FROM quiz_question";
        return jdbcTemplate.query(sql, new QuizQuestionRowMapper());
    }

    public QuizQuestion findById(int id) {
        String sql = "SELECT * FROM quiz_question WHERE id=?";
        return jdbcTemplate.queryForObject(sql, new QuizQuestionRowMapper(), id);
    }

    public void saveQuestion(QuizQuestion q) {
        String sql = "INSERT INTO quiz_question (question, option_a, option_b, option_c, option_d, correct_option) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                q.getQuestion(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption()
        );
    }
}
