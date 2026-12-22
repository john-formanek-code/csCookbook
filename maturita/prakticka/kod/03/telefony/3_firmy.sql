SELECT telefony_firmy_nazev AS nazev,
       telefony_firmy_ico AS ico,
       telefony_firmy_telefon AS telefon
FROM telefony_firmy
WHERE telefony_firmy_mesto NOT IN
      (SELECT telefony_domacnosti_mesto FROM telefony_domacnosti);
