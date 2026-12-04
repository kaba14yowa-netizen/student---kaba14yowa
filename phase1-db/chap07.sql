--- 1. 2026年6月1日以降の売上金額の合計を求める
-- orders（注文）とproducts（商品）を結合し、注文日が2026-06-01以降の行について「単価 × 数量」の合計を算出する
SELECT
    SUM(p.price * o.quantity) AS 売上合計
FROM orders o
INNER JOIN products p ON o.product_id = p.id
WHERE o.ordered_at >= '2026-06-01';

-- 2. カテゴリごとの売上金額を大きい順に並べる
-- orders（注文）とproducts（商品）を結合し、カテゴリごとにグループ化して「単価 × 数量」の合計を算出し、降順で並べ替える
SELECT
    p.category AS カテゴリ,
    SUM(p.price * o.quantity) AS 売上金額
FROM orders o
INNER JOIN products p ON o.product_id = p.id
GROUP BY p.category
ORDER BY 売上金額 DESC;

-- 3. 注文回数がいちばん多い顧客を求める（同数全員）
-- 顧客ごとの注文回数を集計し、その最大値（サブクエリで取得）と注文回数が一致する顧客をすべて抽出する
SELECT
    c.name AS 顧客名,
    COUNT(o.id) AS 注文回数
FROM customers c
INNER JOIN orders o ON c.id = o.customer_id
GROUP BY c.id, c.name
HAVING COUNT(o.id) = (
    SELECT MAX(order_count)
    FROM (
        SELECT COUNT(id) AS order_count
        FROM orders
        GROUP BY customer_id
    ) AS counts
);

-- 4. 登録だけして一度も注文していない顧客を求める
-- customers（顧客）を基準にorders（注文）を左外部結合し、注文データが存在しない（NULL）顧客を抽出する
SELECT
    c.name AS 顧客名
FROM customers c
LEFT JOIN orders o ON c.id = o.customer_id
WHERE o.id IS NULL;
