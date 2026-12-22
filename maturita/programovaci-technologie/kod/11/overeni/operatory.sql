SELECT nazev FROM kniha WHERE cena < 200 AND rok > 1900;
SELECT nazev FROM kniha WHERE rok BETWEEN 1936 AND 1949;
SELECT prijmeni FROM ctenar WHERE mesto IN ('Jihlava', 'Telč');
SELECT nazev FROM kniha WHERE id_autor IS NULL;
