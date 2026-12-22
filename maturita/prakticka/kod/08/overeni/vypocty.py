"""Kontrola čísel v tématu 08. Spuštění: python3 vypocty.py"""
# tržby 1. 4. 2007 ze sestavy v P33, s. 7: produkt, cena, množství, tržby
R = [('cukr',15.5,100,1645),('cukr',15.9,145,2305.5),('cukr',15.6,150,2430),('máslo',22.5,70,1687.5),('máslo',22.3,88,1962.4),
     ('mléko',11,80,880),('mléko',10.2,84,856.8),('mouka',8.5,78,785),('mouka',8.6,88,756.8)]
def souhrn(R):
    s = {}
    for p, _, _, t in R: s[p] = s.get(p, 0) + t
    c = sum(s.values()); print({p: round(t, 1) for p, t in s.items()}, 'celkem', round(c, 1), 'řádků', len(R))
    print({p: (round(100*t/c, 3), round(100*t/c, 1), round(100*t/c)) for p, t in s.items()}, 'součet zaokr. na 1 des.', round(sum(round(100*t/c, 1) for t in s.values()), 1), 'na celá', sum(round(100*t/c) for t in s.values()))
souhrn(R)
print('nesedí cena × množství:', [(p, c, m, t, round(c*m, 1)) for p, c, m, t in R if abs(c*m - t) > 0.05])
print('součet cena × množství', round(sum(c*m for _, c, m, _ in R), 1))
R2 = [('cukr',15.5,100,1550)] + R[1:]; souhrn(R2)      # opravený první řádek: cena × množství
# osnova z P70, s. 3: úroveň nadpisu a text
O = """1 Účinné sdílení informací
2 Knihovny snímků
2 Formáty PowerPoint XML
2 Uložení ve formátu PDF nebo XPS
1 Ochrana a správa prezentací
2 Zabránění změnám v konečné verzi dokumentu
2 Hledání a odebrání skrytých metadat a osobních informací v dokumentech
3 Kontrola metadat ke kontrole
3 Najít a odebrat informace
3 poznámky
3 rukopisné poznámky
3 vlastnosti dokumentu
3 informace serveru správy dokumentů
3 neviditelné objekty
3 obsah nacházející se mimo snímky
3 poznámky prezentace
3 vlastní data XML
2 Přidání digitálního podpisu k prezentaci
2 Správa přístupových práv k informacím
1 Správa vlastností dokumentu na panelu Informace o dokumentu
1 Diagnostické nástroje sady Office
2 Obnovení aplikace""".split('\n')
sn = []
for r in O:
    u, t = int(r[0]), r[2:]
    if u == 1: sn.append([t, 0, 0])
    else: sn[-1][u-1] += 1
print('snímků', len(sn)); [print(' ', x, 'řádků', x[1]+x[2]) for x in sn]
# tabulka z P70, s. 4
T = {'A':(25,15,18),'B':(20,13,15),'C':(32,14,23),'D':(27,17,20)}
print('součty sloupců', [sum(v[i] for v in T.values()) for i in range(3)], 'maximum', max(max(v) for v in T.values()))
