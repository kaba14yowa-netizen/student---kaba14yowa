package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductUpdate {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "パスワード";

    public static void main(String[] args) {
        String sql = "UPDATE products SET price = ? WHERE name = ?";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, 550);
            statement.setString(2, "色鉛筆");

            int count = statement.executeUpdate();
            System.out.println(count + "件を更新しました。");
        } catch (SQLException e) {
            System.out.println("更新に失敗しました：" + e.getMessage());
        }
    }
}