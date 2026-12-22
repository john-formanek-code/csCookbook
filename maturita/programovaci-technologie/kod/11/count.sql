SELECT COUNT(*) AS radku, COUNT(vraceno) AS vracenych,
       COUNT(DISTINCT id_ctenar) AS ctenaru
FROM vypujcka;
