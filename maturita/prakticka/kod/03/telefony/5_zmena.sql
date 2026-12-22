UPDATE telefony_domacnosti SET telefony_domacnosti_mesto = 'Jihlava'
WHERE telefony_domacnosti_mesto = 'Praha';

UPDATE telefony_firmy SET telefony_firmy_mesto = 'Jihlava'
WHERE telefony_firmy_mesto = 'Praha';

SELECT telefony_domacnosti_jmeno AS jmeno, telefony_domacnosti_mesto AS mesto
FROM telefony_domacnosti;
