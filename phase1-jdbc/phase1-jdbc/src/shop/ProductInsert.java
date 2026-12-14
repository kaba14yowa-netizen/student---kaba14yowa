package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductInsert {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "10011030Yw-";

    public static void main(String[] args) {
        String sql = "INSERT INTO products (name, category, price) VALUES (?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "色鉛筆");
            statement.setString(2, "文房具");
            statement.setInt(3, 600);

            int count = statement.executeUpdate();
            System.out.println(count + "件を追加しました。");
        } catch (SQLException e) {
            System.out.println("追加に失敗しました：" + e.getMessage());
        }
    }
}