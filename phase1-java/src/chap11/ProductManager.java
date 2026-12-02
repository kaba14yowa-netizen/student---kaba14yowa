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
        String maxName = "";
        
        String searchName = "バナナ";
        boolean isFound = false;

        for (Product p : list) {
            p.showInfo();
            total += p.getPrice();
            
            if(p.getName().equals(searchName)) {
            isFound = true;
            
            }
            
            if (p.getPrice() > maxPrice) {
            maxPrice = p.getPrice();
            maxName = p.getName();
            
            }
            
        }

        System.out.println("商品数:" + list.size() + "件");
        System.out.println("合計:" + total + "円");
        System.out.println("最高額:" + maxName + "(" + maxPrice + "円)");
        System.out.println(isFound);
        
     }
        
}