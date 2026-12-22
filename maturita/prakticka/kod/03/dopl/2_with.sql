WITH pocty AS (
  SELECT id_ctenar, COUNT(*) AS pocet
  FROM vypujcka
  GROUP BY id_ctenar
)
SELECT ctenar.prijmeni, pocty.pocet
FROM pocty JOIN ctenar ON pocty.id_ctenar = ctenar.id_ctenar
WHERE pocty.pocet = (SELECT MAX(pocet) FROM pocty);
