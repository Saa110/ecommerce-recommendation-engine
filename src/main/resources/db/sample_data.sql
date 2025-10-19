-- Sample data for users
INSERT INTO users (user_id, name, email, preferences) VALUES
(1, 'Alice', 'alice@example.com', 'electronics, books'),
(2, 'Bob', 'bob@example.com', 'clothing, sports'),
(3, 'Charlie', 'charlie@example.com', 'home, garden'),
(4, 'David', 'david@example.com', 'electronics, music'),
(5, 'Eve', 'eve@example.com', 'books, clothing');

-- Sample data for products
INSERT INTO products (product_id, name, category, price) VALUES
(1, 'Smartphone', 'electronics', 699.99),
(2, 'Laptop', 'electronics', 999.99),
(3, 'T-shirt', 'clothing', 19.99),
(4, 'Gardening Tools', 'home', 49.99),
(5, 'Novel', 'books', 14.99),
(6, 'Headphones', 'electronics', 199.99),
(7, 'Sports Shoes', 'sports', 89.99),
(8, 'Coffee Maker', 'home', 29.99);

-- Sample data for purchases
INSERT INTO purchases (user_id, product_id, purchase_date) VALUES
(1, 1, '2023-01-15'),
(1, 5, '2023-01-20'),
(2, 3, '2023-02-10'),
(2, 7, '2023-02-15'),
(3, 4, '2023-03-05'),
(4, 2, '2023-03-10'),
(5, 6, '2023-03-20'),
(5, 8, '2023-03-25');