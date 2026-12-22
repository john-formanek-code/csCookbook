SELECT osoba_prijmeni, osoba_jmeno FROM osoba
WHERE osoba_email LIKE '%centrum.cz'
GROUP BY osoba_prijmeni;

SELECT osoba_prijmeni, osoba_jmeno FROM osoba
WHERE osoba_email LIKE '%@centrum.cz'
ORDER BY osoba_prijmeni;
