-- カテゴリごとの商品数と平均価格（一つの分で両方出す）
SELECT 
COUNT(*) AS total_name, 
AVG(price) AS average_price 
FROM products
GROUP BY category;

--都道府県ごとの顧客数
SELECT prefecture, COUNT(*) AS prefecture_count
FROM customers
GROUP BY prefecture;

-- 商品IDごとの合計販売個数を、合計の多い順に
SELECT product_id, SUM(quantity) AS total_quantity
FROM orders
GROUP BY product_id
ORDER BY total_quantity DESC;

-- 結果のうち、合計販売個数が個以上のものだけ
SELECT product_id, SUM(quantity) AS total_quantity
FROM orders
GROUP BY product_id
HAVING SUM(quantity) >= 5
ORDER BY total_quantity DESC;