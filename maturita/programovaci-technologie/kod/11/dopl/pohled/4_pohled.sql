CREATE VIEW nevracene AS
SELECT ctenar.prijmeni, kniha.nazev, vypujcka.pujceno
FROM vypujcka
JOIN ctenar ON vypujcka.id_ctenar = ctenar.id_ctenar
JOIN kniha ON vypujcka.id_kniha = kniha.id_kniha
WHERE vypujcka.vraceno IS NULL;

SELECT nazev, pujceno FROM nevracene WHERE prijmeni = 'Dvořák';
