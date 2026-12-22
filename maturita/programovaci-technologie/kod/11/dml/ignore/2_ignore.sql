INSERT IGNORE INTO ctenar (jmeno, prijmeni, email)
VALUES ('Ivan', 'Horák', 'ivan@example.cz'),
       ('Adam', 'Dvořák', 'adam@example.cz'),
       ('Lucie', 'Bílá', 'lucie@example.cz');

SELECT prijmeni, email FROM ctenar WHERE email LIKE 'i%' OR email LIKE 'l%';
