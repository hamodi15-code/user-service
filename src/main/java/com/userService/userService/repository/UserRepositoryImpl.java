package com.userService.userService.repository;

import com.userService.userService.model.User;
import com.userService.userService.repository.mapper.UserRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private static final String USER_TABLE_NAME = "users";

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public User getUserById(Long id) {
        String sql = "SELECT * FROM " + USER_TABLE_NAME + " WHERE id = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new UserRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public List<User> getAllUsers() {
        String sql = "SELECT * FROM " + USER_TABLE_NAME;
        return jdbcTemplate.query(sql, new UserRowMapper());
    }

    @Override
    public Long createUser(User user) {
        String sql = "INSERT INTO " + USER_TABLE_NAME +
                " (first_name, last_name, email, age, address, join_date) VALUES (?, ?, ?, ?, ?, ?)" ;

        jdbcTemplate.update(
                sql,
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getAddress(),
                new java.sql.Date(user.getJoinDate().getTime())
        );

        return jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
    }

    @Override
    public void updateUser(User user, Long id) {
        String sql = "UPDATE " + USER_TABLE_NAME +
                " SET first_name = ?, last_name = ?, email = ?, age = ?, address = ?, join_date = ? " +
                " WHERE id = ?";

        jdbcTemplate.update(sql,
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getAddress(),
                new java.sql.Date(user.getJoinDate().getTime()),
                id
        );

    }

    @Override
    public void deleteUser(Long id) {
        String sql = "DELETE FROM " + USER_TABLE_NAME + " WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
