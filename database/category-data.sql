USE nexus;

INSERT IGNORE INTO categories
(name, description, image_url, is_active, created_at, updated_at)
VALUES
('Electronics', 'Electronic gadgets and devices', NULL, TRUE, NOW(), NOW()),
('Furniture', 'Home and office furniture', NULL, TRUE, NOW(), NOW()),
('Fashion', 'Clothing and fashion accessories', NULL, TRUE, NOW(), NOW()),
('Books', 'Books and educational materials', NULL, TRUE, NOW(), NOW()),
('Sports', 'Sports equipment and accessories', NULL, TRUE, NOW(), NOW()),
('Vehicles', 'Cars, bikes and other vehicles', NULL, TRUE, NOW(), NOW());