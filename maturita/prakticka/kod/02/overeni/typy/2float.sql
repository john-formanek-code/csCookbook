CREATE TABLE platby (jako_float FLOAT, jako_decimal DECIMAL(10,2)) ENGINE=InnoDB;
INSERT INTO platby VALUES (0.10, 0.10), (0.20, 0.20), (0.70, 0.70);
SELECT SUM(jako_float), SUM(jako_decimal) FROM platby;
SELECT jako_float = 0.10 AS float_se_rovna, jako_decimal = 0.10 AS decimal_se_rovna FROM platby LIMIT 1;
