EXPLAIN SELECT * FROM ctenar WHERE email = 'adam@example.cz';
EXPLAIN SELECT * FROM ctenar WHERE mesto = 'Jihlava';
SELECT NULL = NULL AS a, NULL <> 1 AS b, 5 NOT IN (1, 2, NULL) AS c;
SELECT prijmeni FROM autor WHERE id_autor NOT IN (SELECT id_autor FROM kniha);
