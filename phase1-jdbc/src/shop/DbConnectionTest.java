package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionTest {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "ここにあなたのrootパスワード";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("データベースに接続できました。");
        } catch (SQLException e) {
            System.out.println("接続に失敗しました：" + e.getMessage());
        }
    }
}