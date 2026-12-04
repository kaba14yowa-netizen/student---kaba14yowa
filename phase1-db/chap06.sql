-- セーフアップデートモードを有効にする
SET SQL_SAFE_UPDATES = 1;

-- 新商品を2件追加する（「シャープペンシル（文房具、300円）」と「緑茶（食品、400円）」）
INSERT INTO products (name, category, price) VALUES
    ('シャープペンシル', '文房具', 300),
    ('緑茶', '食品', 400);

-- 追加した2件がテーブルに入っていることと、振られたidをSELECTで確かめる
SELECT * FROM products;

-- （UPDATEの前に同じWHEREのSELECTで対象行を確かめる）
SELECT * FROM products WHERE id = 10;

UPDATE products
SET price = 280
WHERE id = 10;

-- 更新後の確認
SELECT * FROM products WHERE id = 10;

-- 緑茶を削除する（DELETEの前に同じWHEREのSELECTで対象行を確かめる）
SELECT * FROM products WHERE id = 11;

DELETE FROM products
WHERE id = 11;

-- 最後に商品の全件をSELECTし、件数が10件になっていることを確かめる
SELECT * FROM products;
