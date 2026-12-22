START TRANSACTION;
DELETE FROM vypujcka WHERE id_ctenar = 1;
DELETE FROM ctenar WHERE id_ctenar = 1;
SELECT COUNT(*) AS ctenaru FROM ctenar;
ROLLBACK;
SELECT COUNT(*) AS ctenaru FROM ctenar;
