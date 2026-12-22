package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "PASS";

    // 接続を作る処理を1か所にまとめる（この中でだけgetConnectionを書く）
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Product> findAll() throws SQLException {
        String sql = "SELECT id, name, category, price FROM products ORDER BY id";
        List<Product> products = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                
                Product product = new Product(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("category"),
                        resultSet.getInt("price"));
                products.add(product);
            }
        }
    return products;
    
}

    public void insert(String name, String category, int price) throws SQLException {
        String sql = "INSERT INTO products (name, category, price) VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setString(2, category);
            statement.setInt(3, price);
            statement.executeUpdate();
        }
    }

    public int updatePrice(int id, int newPrice) throws SQLException {
        String sql = "UPDATE products SET price = ? WHERE id = ?";

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, newPrice);
            statement.setInt(2, id);
            return statement.executeUpdate();
            
        }
    }

     public List<Product> findByCategory(String category) throws SQLException {

                String sql = "SELECT id, name, category, price FROM products WHERE category = ? ORDER BY price ASC";

                List<Product> products = new ArrayList<>();

                try (Connection connection = getConnection();
                     PreparedStatement statement = connection.prepareStatement(sql)) {

                    statement.setString(1, category);

                    try (ResultSet resultSet = statement.executeQuery()) {

                        while (resultSet.next()) {

                            Product product = new Product(
                                    resultSet.getInt("id"),
                                    resultSet.getString("name"),
                                    resultSet.getString("category"),
                                    resultSet.getInt("price"));

                            products.add(product);
                        }
                    }
                }

                return products;
     }
}