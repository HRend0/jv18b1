CREATE DATABASE product_db;

CREATE TABLE Product (
    Product_Id SERIAL PRIMARY KEY,
    Product_Name VARCHAR(100) NOT NULL UNIQUE,
    Product_Price FLOAT NOT NULL CHECK (Product_Price > 0),
    Product_Title VARCHAR(200) NOT NULL,
    Product_created DATE NOT NULL,
    Product_catalog VARCHAR(100) NOT NULL,
    Product_Status BIT NOT NULL DEFAULT '1'
);

CREATE OR REPLACE FUNCTION get_all_products()
    RETURNS TABLE(id INT, name VARCHAR, price FLOAT, title VARCHAR, created DATE, catalog VARCHAR, status BIT) AS $$
BEGIN
    RETURN QUERY SELECT Product_Id, Product_Name, Product_Price, Product_Title, Product_created, Product_catalog, Product_Status FROM Product;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE insert_product(
    p_name VARCHAR, p_price FLOAT, p_title VARCHAR, p_created DATE, p_catalog VARCHAR, p_status BIT
) AS $$
BEGIN
    INSERT INTO Product (Product_Name, Product_Price, Product_Title, Product_created, Product_catalog, Product_Status)
    VALUES (p_name, p_price, p_title, p_created, p_catalog, p_status);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE update_product(
    p_id INT, p_name VARCHAR, p_price FLOAT, p_title VARCHAR, p_created DATE, p_catalog VARCHAR, p_status BIT
) AS $$
BEGIN
    UPDATE Product
    SET Product_Name = p_name, Product_Price = p_price, Product_Title = p_title,
        Product_created = p_created, Product_catalog = p_catalog, Product_Status = p_status
    WHERE Product_Id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE delete_product(p_id INT) AS $$
BEGIN
    DELETE FROM Product WHERE Product_Id = p_id;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION search_product_by_name(p_name VARCHAR)
    RETURNS TABLE(id INT, name VARCHAR, price FLOAT, title VARCHAR, created DATE, catalog VARCHAR, status BIT) AS $$
BEGIN
    RETURN QUERY
        SELECT Product_Id, Product_Name, Product_Price, Product_Title, Product_created, Product_catalog, Product_Status
        FROM Product
        WHERE Product_Name ILIKE '%' || p_name || '%';
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION get_products_sorted_by_price()
    RETURNS TABLE(id INT, name VARCHAR, price FLOAT, title VARCHAR, created DATE, catalog VARCHAR, status BIT) AS $$
BEGIN
    RETURN QUERY
        SELECT Product_Id, Product_Name, Product_Price, Product_Title, Product_created, Product_catalog, Product_Status
        FROM Product
        ORDER BY Product_Price ASC;
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION count_products_by_catalog()
    RETURNS TABLE(catalog_name VARCHAR, total_count BIGINT) AS $$
BEGIN
    RETURN QUERY
        SELECT Product_catalog, COUNT(*)
        FROM Product
        GROUP BY Product_catalog;
END;
$$ LANGUAGE plpgsql;