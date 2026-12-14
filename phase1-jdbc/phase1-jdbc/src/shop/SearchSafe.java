package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchSafe {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "pass";

    public static void main(String[] args) {
        String inputName = "' OR '1'='1";

        String sql = "SELECT name, price FROM products WHERE name = ?";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, inputName);

            try (ResultSet resultSet = statement.executeQuery()) {
                int count = 0;
                while (resultSet.next()) {
                    System.out.println(resultSet.getString("name") + "：" + resultSet.getInt("price") + "円");
                    count++;
                }
                System.out.println("取り出した件数：" + count);
            }
        } catch (SQLException e) {
            System.out.println("エラー：" + e.getMessage());
        }
    }
}
