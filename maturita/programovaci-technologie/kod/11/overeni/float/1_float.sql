CREATE TABLE ceny (nepresna FLOAT, presna DECIMAL(7,2));
INSERT INTO ceny VALUES (0.10, 0.10), (0.20, 0.20);
SELECT SUM(nepresna) AS nepresna, SUM(presna) AS presna,
       SUM(nepresna) = 0.3 AS shoda_float, SUM(presna) = 0.3 AS shoda_decimal
FROM ceny;
