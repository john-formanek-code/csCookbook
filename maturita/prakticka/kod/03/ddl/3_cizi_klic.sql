CREATE TABLE clanek (id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, id_autor INT NULL);
ALTER TABLE clanek ADD FOREIGN KEY (id_autor) REFERENCES autor(id_autor) ON DELETE SET NULL;

INSERT INTO clanek (id_autor) VALUES (4), (3);
DELETE FROM autor WHERE id_autor = 4;
SELECT * FROM clanek;
