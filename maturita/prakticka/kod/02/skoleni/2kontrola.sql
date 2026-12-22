SELECT u.id_ucitele, u.prijmeni, u.aprobace, a.nazev,
       v.kurz, v.datum, k.cena_kurzu
FROM vzdelavani v
  JOIN ucitele u  ON u.id_ucitele = v.id_ucitele
  JOIN aprobace a ON a.zkratka = u.aprobace
  JOIN kurzy k    ON k.zkratka = v.kurz
ORDER BY u.id_ucitele, v.datum;
