-- věk k 22. 12. 2026: rozdíl let, rozdíl let s opravou narozenin, skutečný věk
SELECT n AS narozen, YEAR(d)-YEAR(n) AS rozdil_let,
       YEAR(d)-YEAR(n) - IF(DATE_FORMAT(n,'%m%d') > DATE_FORMAT(d,'%m%d'),1,0) AS opraveno,
       TIMESTAMPDIFF(YEAR,n,d) AS skutecny
FROM (SELECT DATE '2026-12-22' AS d) dnes,
     (SELECT DATE '2008-12-31' AS n UNION ALL SELECT DATE '2008-12-22' UNION ALL SELECT DATE '2008-03-05' UNION ALL SELECT DATE '2008-12-23') lide;
SELECT COUNT(*) AS neshod FROM (
  SELECT seq, YEAR(d)-YEAR(n) - IF(DATE_FORMAT(n,'%m%d') > DATE_FORMAT(d,'%m%d'),1,0) AS a, TIMESTAMPDIFF(YEAR,n,d) AS b
  FROM (SELECT seq, DATE '1990-01-01' + INTERVAL seq DAY AS n, DATE '2026-12-22' AS d FROM seq_0_to_12000) x) y WHERE a<>b;
SELECT ROUND(2.5) AS maria, 85500*0.9 AS podruhe, 95000*0.9 AS poprve, ROUND(5698.10/26,2) AS kolecko, ROUND(7598.10/26,2) AS pergola, ROUND(1.10*1.10,2) AS dvakrat10;
SELECT DATE '2004-05-08' + INTERVAL 365*5+1 DAY AS kveten, DATE '2004-05-08' + INTERVAL 5 YEAR AS kveten_presne, DATE '2004-01-10' + INTERVAL 365*5+1 DAY AS leden, DATE '2004-01-10' + INTERVAL 5 YEAR AS leden_presne;
