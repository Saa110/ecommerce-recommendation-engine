-- SQL script to seed the database with initial data for users and products

-- Insert sample users
INSERT INTO users (user_id, name, email, preferences) VALUES
(1, 'Alice', 'alice@example.com', 'electronics, books'),
(2, 'Bob', 'bob@example.com', 'clothing, sports'),
(3, 'Charlie', 'charlie@example.com', 'home, garden'),
(4, 'Diana', 'diana@example.com', 'electronics, fashion');

-- Insert sample products
INSERT INTO products (product_id, name, category, price) VALUES
(1, 'Smartphone', 'electronics', 699.99),
(2, 'Laptop', 'electronics', 999.99),
(3, 'T-shirt', 'clothing', 19.99),
(4, 'Gardening Tools', 'garden', 49.99),
(5, 'Novel Book', 'books', 14.99),
(6, 'Sports Shoes', 'sports', 89.99),
(7, 'Fashion Jacket', 'fashion', 129.99);

-- Insert sample purchases
INSERT INTO purchases (user_id, product_id, purchase_date) VALUES
(1, 1, '2023-10-01'),
(1, 5, '2023-10-02'),
(2, 3, '2023-10-03'),
(3, 4, '2023-10-04'),
(4, 2, '2023-10-05'),
(4, 6, '2023-10-06');