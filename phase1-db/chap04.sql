-- すべての注文の一覧。注文ID・注文日・顧客名・商品名・数量を、注文日の古い順に並べる（20行になります）
SELECT
    o.id AS order_id,
    o.ordered_at AS order_date,
    c.name AS customer_name,
    p.name AS product_name,
    o.quantity AS quantity
FROM orders o
INNER JOIN customers c ON o.customer_id = c.id
INNER JOIN products p ON o.product_id = p.id
ORDER BY o.ordered_at ASC, o.id ASC;

-- 一度も注文されていない商品の名前
SELECT
    p.name AS product_name
FROM products p
LEFT JOIN orders o ON p.id = o.product_id
WHERE o.id IS NULL;

-- 商品ごとの注文回数。一度も注文されていない商品も0回として含め、すべての商品を表示する
SELECT
    p.name AS product_name,
    COUNT(o.id) AS order_count
FROM products p
LEFT JOIN orders o ON p.id = o.product_id
GROUP BY p.id, p.name
ORDER BY order_count DESC, p.id ASC;


