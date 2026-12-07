
package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductRegisterTask {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/shop";
        String user = "root";
        String password = "10011030Yw-";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // ① 商品を追加する
            String insertSql = "INSERT INTO products (name, category, price) VALUES (?, ?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {

                ps.setString(1, "りんご");
                ps.setString(2, "食品");
                ps.setInt(3, 150);

                ps.executeUpdate();

                System.out.println("商品を追加しました");
            }

            // ② 商品の価格を変更する
            String updateSql = "UPDATE products SET price = ? WHERE name = ?";

            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {

                ps.setInt(1, 200);
                ps.setString(2, "りんご");

                ps.executeUpdate();

                System.out.println("価格を変更しました");
            }

            // ③ 全商品を取得して表示する
            String selectSql = "SELECT * FROM products";

            try (PreparedStatement ps = conn.prepareStatement(selectSql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    System.out.println(
                        rs.getInt("id") + " , " +
                        rs.getString("name") + " , " +
                        rs.getString("category") + " , " +
                        rs.getInt("price") + "円"
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
