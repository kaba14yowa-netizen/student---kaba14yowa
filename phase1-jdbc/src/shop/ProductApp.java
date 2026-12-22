package shop;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class ProductApp {

    public static void main(String[] args) {

        ProductDao dao = new ProductDao();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println();
            System.out.println("=== 商品管理 ===");
            System.out.println("1: 一覧  2: 登録  3: 価格変更  4: カテゴリで絞って一覧  0: 終了");

            System.out.print("番号を入力してください：");
            String choice = scanner.nextLine();

            try {

                if (choice.equals("1")) {
                    showAll(dao);

                } else if (choice.equals("2")) {
                    register(dao, scanner);

                } else if (choice.equals("3")) {
                    changePrice(dao, scanner);
                    
                } else if (choice.equals("4")) {
                    showByCategory(dao, scanner);

                } else if (choice.equals("0")) {
                    System.out.println("終了します。");
                    break;

                } else {
                    System.out.println("0〜4の番号を入力してください。");
                }

            } catch (SQLException e) {
                System.out.println("データベースの操作でエラーが起きました：" + e.getMessage());
            }
        }
    }

    static void showAll(ProductDao dao) throws SQLException {

        List<Product> products = dao.findAll();

        System.out.println("--- 商品一覧（" + products.size() + "件）---");

        for (Product product : products) {
            product.showInfo();
        }
    }

    static void register(ProductDao dao, Scanner scanner) throws SQLException {

        System.out.print("商品名：");
        String name = scanner.nextLine();

        System.out.print("カテゴリ：");
        String category = scanner.nextLine();

        System.out.print("価格：");
        int price = Integer.parseInt(scanner.nextLine());

        dao.insert(name, category, price);

        System.out.println(name + "を登録しました。");
    }

    static void changePrice(ProductDao dao, Scanner scanner) throws SQLException {

        System.out.print("価格を変える商品のid：");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("新しい価格：");
        int newPrice = Integer.parseInt(scanner.nextLine());

        int count = dao.updatePrice(id, newPrice);

        if (count == 0) {
            System.out.println("id " + id + " の商品は見つかりませんでした。");
        } else {
            System.out.println("価格を変更しました。");
        }
    }
    
    static void showByCategory(ProductDao dao, Scanner scanner) throws SQLException {

        System.out.print("カテゴリ：");
        String category = scanner.nextLine();

        List<Product> products = dao.findByCategory(category);

        if (products.isEmpty()) {
            System.out.println("そのカテゴリの商品はありません。");
        } else {
            for (Product product : products) {
                product.showInfo();
            }
        }
    }
}