SELECT telefony_domacnosti_mesto AS mesto, COUNT(*) AS pocet
FROM telefony_domacnosti
GROUP BY telefony_domacnosti_mesto;
