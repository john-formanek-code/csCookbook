SELECT telefony_domacnosti_jmeno AS jmeno,
       telefony_domacnosti_mesto AS mesto,
       telefony_domacnosti_telefon AS telefon
FROM telefony_domacnosti
WHERE telefony_domacnosti_mesto = 'Praha';
