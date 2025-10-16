package com.example.recommender.datastore;

import com.example.recommender.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    private JdbcManager jdbcManager;

    public UserDao(JdbcManager jdbcManager) {
        this.jdbcManager = jdbcManager;
    }

    public User getUserById(int userId) {
        User user = null;
        String query = "SELECT * FROM users WHERE user_id = ?";
        try (Connection connection = jdbcManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                user = new User();
                user.setId(resultSet.getInt("user_id"));
                user.setName(resultSet.getString("name"));
                user.setPreferences(resultSet.getString("preferences"));
                // Populate other user fields as necessary
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    public void updateUserPreferences(int userId, String preferences) {
        String query = "UPDATE users SET preferences = ? WHERE user_id = ?";
        try (Connection connection = jdbcManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, preferences);
            statement.setInt(2, userId);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String query = "SELECT * FROM users";
        try (Connection connection = jdbcManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getInt("user_id"));
                user.setName(resultSet.getString("name"));
                user.setPreferences(resultSet.getString("preferences"));
                // Populate other user fields as necessary
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
}