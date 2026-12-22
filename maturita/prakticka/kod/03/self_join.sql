SELECT c1.prijmeni, c2.prijmeni AS soused, c1.mesto
FROM ctenar c1
JOIN ctenar c2 ON c1.mesto = c2.mesto AND c1.id_ctenar < c2.id_ctenar;
