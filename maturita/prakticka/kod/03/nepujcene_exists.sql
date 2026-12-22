SELECT nazev FROM kniha
WHERE NOT EXISTS (SELECT * FROM vypujcka
                  WHERE vypujcka.id_kniha = kniha.id_kniha);
