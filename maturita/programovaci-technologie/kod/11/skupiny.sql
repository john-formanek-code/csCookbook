SELECT mesto, COUNT(*) AS pocet
FROM ctenar
GROUP BY mesto
ORDER BY pocet DESC, mesto;
