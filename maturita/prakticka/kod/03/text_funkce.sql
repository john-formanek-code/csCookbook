SELECT CONCAT(prijmeni, ' ', LEFT(jmeno, 1), '.') AS ctenar,
       UPPER(mesto) AS mesto,
       IFNULL(email, 'neuveden') AS email
FROM ctenar;
