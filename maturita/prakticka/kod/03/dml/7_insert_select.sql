CREATE TABLE archiv (nazev VARCHAR(80), rok INT);
INSERT INTO archiv (nazev, rok)
SELECT nazev, rok FROM kniha WHERE rok < 1930;
SELECT * FROM archiv;
