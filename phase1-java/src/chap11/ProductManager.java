package chap11;

import java.util.ArrayList;

public class ProductManager {

    public static void main(String[] args) {
        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product("りんご", 150));
        list.add(new Product("みかん", 100));
        list.add(new Product("バナナ", 200));

        int total = 0;

        for (Product p : list) {
            p.showInfo();
            total += p.getPrice();
        }

        System.out.println("合計金額:" + total + "円");
    }
}
