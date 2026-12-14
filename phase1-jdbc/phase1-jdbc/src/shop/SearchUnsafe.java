package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SearchUnsafe {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "パスワード";

    public static void main(String[] args) {
        // 利用者が検索欄に打ち込んだ文字列を、この変数で表す
        String inputName =  "' OR '1'='1";

        // 入力を、そのままSQLの文字列につなげて組み立てる（危ない書き方）
        String sql = "SELECT name, price FROM products WHERE name = '" + inputName + "'";
        System.out.println("組み立てたSQL：" + sql);

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            int count = 0;
            while (resultSet.next()) {
                System.out.println(resultSet.getString("name") + "：" + resultSet.getInt("price") + "円");
                count++;
            }
            System.out.println("取り出した件数：" + count);
        } catch (SQLException e) {
            System.out.println("エラー：" + e.getMessage());
        }
    }
}