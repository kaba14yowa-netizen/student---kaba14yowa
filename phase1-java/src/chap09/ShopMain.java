package chap09;

public class ShopMain {

    public static void main(String[] args) {
        Product[]products = {
                new Book("Java入門", 2800, "山田太郎"),
                new Food("チョコレート", 350, "2026-12-31"),
                new Goods("洗剤", 400),
                new Drink("オレンジジュース", 200, 500),
        };
        
        for (Product product : products) {
            product.showInfo();
        }
        
        Discountable[] saleItems = {
                new Food("チョコレート", 350, "2026-12-31"),
                new Goods("洗剤", 400),
                new Drink("オレンジジュース", 200, 500)
        };
        
        int discountedTotal = 0;
        for (Discountable item : saleItems) {
            int price = item.discountedPrice();
            System.out.println("割引後：" + price + "円");
            discountedTotal += price;
        }
        
        System.out.println("割引後合計：" + discountedTotal + "円");
        

     }

 }
