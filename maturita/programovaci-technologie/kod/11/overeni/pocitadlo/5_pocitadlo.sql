CREATE TABLE pokus (id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, x CHAR(1));
INSERT INTO pokus (x) VALUES ('a'), ('b'), ('c');

DELETE FROM pokus;
INSERT INTO pokus (x) VALUES ('d');
SELECT * FROM pokus;

TRUNCATE TABLE pokus;
INSERT INTO pokus (x) VALUES ('e');
SELECT * FROM pokus;
