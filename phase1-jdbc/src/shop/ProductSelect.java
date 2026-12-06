package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductSelect {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = "10011030Yw-";

    public static void main(String[] args) {
        String sql = "SELECT id, name, category, price FROM products WHERE category = '文房具' ORDER BY price";
        ArrayList<Product> products = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String category = resultSet.getString("category");
                int price = resultSet.getInt("price");

                Product product = new Product(id, name, category, price);
                products.add(product);
            }
        } catch (SQLException e) {
            System.out.println("データの取得に失敗しました：" + e.getMessage());
            return;
        }

        System.out.println("商品は" + products.size() + "件です。");
        for (Product product : products) {
            product.showInfo();
        }
    }
}