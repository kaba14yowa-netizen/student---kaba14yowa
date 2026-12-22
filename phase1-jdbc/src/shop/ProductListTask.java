package shop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductListTask {

    static final String URL = "jdbc:mysql://localhost:3306/shop";
    static final String USER = "root";
    static final String PASSWORD = System.getenv("DB_PASSWORD");
    
    public static void main(String[] args) {
        String sql = "SELECT id, name, category, price FROM products ORDER BY id";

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

        int total = 0;

        for (Product product : products) {
            
            System.out.println(
                    product.getId() +
                    product.getName() +
                    product.getCategory() +
                    product.getPrice() + "円"
                );
            
            
            total = total + product.getPrice();
            
            
        }

        System.out.println("合計：" + total + "円");
        }
    }
