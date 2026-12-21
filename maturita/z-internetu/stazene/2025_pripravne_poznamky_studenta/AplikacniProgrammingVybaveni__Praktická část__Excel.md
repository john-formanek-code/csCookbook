# Datum
- Dostat další pracovní den z datumu
	- =WORKDAY(N4+90,-1) :LiArrowBigRight: Přidá 90 dní k aktuálnímu datumu
		- -1 :LiArrowBigRight: Předešlý
		- 1 :LiArrowBigRight: Budoucí
- Počet dní mezi 2ma datumy
	- =DAYS(C55,B55)
- Jaký den v týdnu je datum
	- =HODNOTA.NA.TEXT(D3,"dddd")
# Finanční funkce
#### Budoucí hodnota
=BUDHODNOTA(úrok, počet let, ,kolik mám na účtě záporně)
=BUDHODNOTA(0.075,12, ,-100000)
#### Součastná hodnota
=SOUČHODNOTA(úrok, počet let, ,Kolik chci mít na účtě záporně)
=SOUČHODNOTA(0.08,25, ,-1000000)
#### Počet období
=POČET.OBDOBÍ(úrok, ,začáteční hodnota v mínusu, konečná hodnota)
=POČET.OBDOBÍ(0.05, ,-10000,20000)
#### Úroková míra
=ÚROKOVÁ.MÍRA(Počet let, ,Kolik mám na začátku v mínusu, kolik chci mít na konci)
=ÚROKOVÁ.MÍRA(8,,-500000,800000)