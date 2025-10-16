package com.example.recommender.datastore;

import com.example.recommender.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    private JdbcManager jdbcManager;

    public ProductDao(JdbcManager jdbcManager) {
        this.jdbcManager = jdbcManager;
    }

    public Product getProductById(int productId) throws SQLException {
        String query = "SELECT * FROM products WHERE id = ?";
        try (Connection connection = jdbcManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, productId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return mapRowToProduct(resultSet);
            }
        }
        return null;
    }

    public List<Product> searchProducts(String keyword) throws SQLException {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM products WHERE name LIKE ?";
        try (Connection connection = jdbcManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, "%" + keyword + "%");
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                products.add(mapRowToProduct(resultSet));
            }
        }
        return products;
    }

    private Product mapRowToProduct(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String name = resultSet.getString("name");
        String category = resultSet.getString("category");
        double price = resultSet.getDouble("price");
        return new Product(id, name, category, price);
    }
}