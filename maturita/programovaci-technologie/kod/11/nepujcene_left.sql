SELECT kniha.nazev
FROM kniha
LEFT JOIN vypujcka ON kniha.id_kniha = vypujcka.id_kniha
WHERE vypujcka.id_vypujcka IS NULL;
