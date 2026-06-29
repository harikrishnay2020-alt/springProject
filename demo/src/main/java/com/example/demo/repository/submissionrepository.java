package com.example.demo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.example.demo.model.userform;

@Repository
public class submissionrepository 
{
    private final JdbcTemplate jdbcTemplate;

    public submissionrepository(JdbcTemplate jdbcTemplate) 
    {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(userform form) 
    {
        String sql = "insert into details(name, email) VALUES (?, ?)";
        jdbcTemplate.update(sql, form.getName(), form.getEmail());
    }
}