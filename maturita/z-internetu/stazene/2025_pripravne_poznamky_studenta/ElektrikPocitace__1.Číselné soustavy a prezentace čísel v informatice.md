---
tags:
  - EPO
---
- ! Převody mezi soustavami
- ! Naučit se + - * /
# Číselné soustavy
> Množina znaků pro zápis čísla

Číselná soustava <font color="#ffff00">je způsob reprezentace čísla</font>

- Rozděluje se na Poziční a Nepoziční soustavy
## Nepoziční soustavy
> <font color="#ffff00">Pozice čísla v čísle **není** důležitá</font>

	Typická nepoziční soustava je Římská Čísla nebo Grayův Kod
- Tyto soustavy mají pravidla podle kterých se musí čísla zapisovat
	- Musí se použít největší možnou číslici IIIIIIII -> VIII 
## Poziční soustavy
> <font color="#ffff00">Pozice číslice má vyliv na výslednou hodnotu</font>

	Tohle je Dekadická, Binární, Hexadecimální, atd. soustava
> Pozice určuje mocninu základu. To nám dá reprezentované číslo

	156 -> 10^2*1 + 10^1*5 + 10^0*6 = 156
	1001 -> 2^3*1 + 2^2*0 + 2^1*0 + 2^1*1 = 9

## Číselné soustavy v IT
- Základní číselné soustavy které se používají jsou <font color="#ffff00">Dekadická, Binární, Hexadecimální a Oktalová.</font>
- Všechno jsou<font color="#ffff00"> poziční soustavy</font>
### Dekadická
- Klasický čísla 0 - 9. 
- Používají ji lidi na počítání. Nevím no
---
### Binární
- Čísla 1 a 0.
- TRUE, FALSE 
- <font color="#ffff00">Hlavní jazyk počítačů</font>
- $ Příklad  - 1001 :LiArrowBigRight: 9
---
### Hexadecimální
- Čísla 0 - F(15)
- Značí se jako <font color="#ffff00">0xFF</font>
- Převod na binar -> Po 4 bitech
- $ Používá se na enkodování Barev a <font color="#ffff00">Adresování paměti</font>
---
### Oktalová
- Čísla 0 - 7
- Převod na binar -> Po 3 bitech
- $ Používá se v Unixových file permisích
---
## Operace s čísli v počítači
- [[#Sčítání]]
- [[#Odčítání]]
- [[#Násobení]]
- [[#Dělení]]
### Sčítání
![[Pasted image 20240926144331.png]]
### Odčítání
- Nejlepší je převrátit číslo na binárně záporné číslo a pak udělt sčítání
![[Pasted image 20240926144402.png]]
### Násobení
![[Pasted image 20240926144420.png]]
### Dělení
![[Pasted image 20240926144437.png]]

---
## Reprezentace čísel
### Záporná čísla
- Tady je několik reprezentací záporného čísla
- Nejčastěji se používá [[#Dvojkový doplněk]]
#### Přímý kód
> První bit se rezervuje pro znaménko.

	10 - 0000 1010
	-10 - 1000 1010

- Má dvě reprezentace 0
- ==Při odečtení 2 a -2 výsledek není 0==
#### Doplňkový kód
##### První Doplněk
- Invertujeme všechny 0 za 1 a naopak
> Př

	2 - 0000 0010
	-2 - 1111 1101
> Nefunguje sčítání
> 2 + (-2) != 0
##### Dvojkový doplněk
- Stejné jako [[#První Doplněk]]
- Ještě přičteme 1
> Př

	2 - 0000 0010
	-2 - 1111 1110
- <font color="#ffff00">Funguje sčítání 2 a -2</font>

---
### Desetinná čísla
> Reprezentují se pomocí standardu IEEE754 pro 4 bajty(32bit)

	první bit je znaménko
	druhý až devátý je exponent
	zbytek je mantisa

Vzorec pro výpočet desetinných čísel je:
**V = (-1)^s * 2(e-127) * (1,f)**
- s -> Sign
- e -> Exponent
- f -> mantisa
![[EPO-Desetinné číslo.png]]
