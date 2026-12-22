SELECT zak.id_zak, zak.prijmeni, zak.trida, trida.tridni,
       predmet.zkratka, predmet.nazev, znamka.znamka
FROM znamka
JOIN zak ON znamka.id_zak = zak.id_zak
JOIN trida ON zak.trida = trida.zkratka
JOIN predmet ON znamka.predmet = predmet.zkratka
ORDER BY zak.id_zak, predmet.zkratka DESC;
