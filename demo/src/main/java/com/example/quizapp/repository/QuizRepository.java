package com.example.quizapp.repository;

import com.example.quizapp.model.QuizQuestion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class QuizRepository {

    private final JdbcTemplate jdbcTemplate;

    public QuizRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    private RowMapper<QuizQuestion> rowMapper = new RowMapper<QuizQuestion>() {
        @Override
        public QuizQuestion mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new QuizQuestion(
                    rs.getInt("id"),
                    rs.getString("question"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_option")
            );
        }
    };

    // Save a question
    public int save(QuizQuestion q) {
        String sql = "INSERT INTO quiz_question (question, option_a, option_b, option_c, option_d, correct_option) VALUES (?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, q.getQuestion(), q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD(), q.getCorrectOption());
    }

    // Get all questions
    public List<QuizQuestion> findAll() {
        String sql = "SELECT * FROM quiz_question";
        return jdbcTemplate.query(sql, rowMapper);
    }
}