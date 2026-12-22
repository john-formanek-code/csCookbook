SELECT nazev FROM kniha
WHERE id_kniha NOT IN (SELECT id_kniha FROM vypujcka);
