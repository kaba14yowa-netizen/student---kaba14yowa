-- 1. セーフアップデートモードを有効にする
SET SQL_SAFE_UPDATES = 1;

USE shop;

-- 2. 新商品を2件追加する
INSERT INTO products (name, category, price)
VALUES
    ('シャープペンシル', '文房具', 300),
    ('緑茶', '食品', 400);

-- 3. 追加した商品とidを確認する
SELECT * FROM products
WHERE name IN ('シャープペンシル', '緑茶');

-- 4. シャープペンシルの価格を変更する
-- 変更前の確認
SELECT * FROM products
WHERE id = 10;

-- 価格を280円に変更
UPDATE products
SET price = 280
WHERE id = 10;

-- 変更後の確認
SELECT * FROM products
WHERE id = 10;

-- 5. 緑茶を削除する
-- 削除前の確認
SELECT * FROM products
WHERE id = 11;

-- 緑茶を削除
DELETE FROM products
WHERE id = 11;

-- 削除後の確認
SELECT * FROM products
WHERE id = 11;

-- 6. 商品の全件を確認する
SELECT * FROM products;

-- 商品の件数を確認する
SELECT COUNT(*) FROM products;
