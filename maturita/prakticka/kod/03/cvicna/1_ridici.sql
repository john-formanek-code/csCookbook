SELECT osoba.osoba_jmeno, osoba.osoba_prijmeni, auto.auto_spz
FROM osoba
JOIN je_ridicem ON osoba.osoba_id = je_ridicem.jeRidicem_osoba_id
JOIN auto ON je_ridicem.jeRidicem_auto_id = auto.auto_id
WHERE auto.auto_znacka = 'Skoda';
