package chap11;

import java.util.ArrayList;

public class ProductManager {

    public static void main(String[] args) {
        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product("りんご", 150));
        list.add(new Product("みかん", 100));
        list.add(new Product("バナナ", 200));
        list.add(new Product("チョコレート", 200));
        list.add(new Product("パン", 300));

        int total = 0;
        int maxPrice = 0; 
        
        String searchName = "バナナ";
        boolean isFound = false;

        for (Product p : list) {
            p.showInfo();
            total += p.getPrice();
            
            if(p.getName().equals(searchName)) {
            isFound = true;
        }
    }

        System.out.println("商品数:" + list.size() + "個");
        System.out.println("合計金額:" + total + "円");
        System.out.println("最高額:" + maxPrice + "円");
        
        if (isFound) {
            System.out.println(searchName + "はリストにあります。");
        } else {
            System.out.println(searchName + "はリストにありません。");
        }
    }
}