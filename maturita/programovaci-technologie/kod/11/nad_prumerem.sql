SELECT nazev, cena FROM kniha
WHERE cena > (SELECT AVG(cena) FROM kniha)
ORDER BY cena DESC;
