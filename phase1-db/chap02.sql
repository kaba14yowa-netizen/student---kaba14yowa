-- 食品の商品の、すべての列
SELECT * FROM products WHERE category = '食品';
-- 価格が５００円以下の商品の名前と価格を安い順に
SELECT name, price FROM products WHERE price <= 500 ORDER BY price;
-- 東京都以外の顧客の、名前と都道府県
SELECT name, prefecture FROM customers WHERE prefecture <> '東京都' ; 
-- 名前が「チョコ」で始まる商品の名前と価格
SELECT name, price FROM products WHERE name LIKE 'チョコ%' ;
-- 食品の中で一番価格が高い商品の、名前と価格（１件だけ）
SELECT name, price FROM products WHERE category = '食品' ORDER BY price DESC LIMIT 1;
-- 大阪府または北海道の顧客の、名前と都道府県
SELECT name, prefecture FROM customers WHERE prefecture = '大阪府' OR prefecture = '北海道';
