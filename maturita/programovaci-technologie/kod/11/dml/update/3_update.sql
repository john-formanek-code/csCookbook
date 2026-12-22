UPDATE vypujcka SET vraceno = '2026-12-01' WHERE id_vypujcka = 2;
UPDATE kniha SET cena = cena * 1.1 WHERE id_autor = 3;

SELECT id_vypujcka, pujceno, vraceno FROM vypujcka WHERE id_vypujcka = 2;
SELECT nazev, cena FROM kniha WHERE id_autor = 3;
