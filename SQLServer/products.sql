SELECT * FROM db_proyecto_1.products;
CREATE INDEX idx_product_name ON products(name);
ALTER TABLE products ADD CONSTRAINT uk_sku UNIQUE (sku);
ALTER TABLE products 
ADD CONSTRAINT uk_product_sku UNIQUE (sku);