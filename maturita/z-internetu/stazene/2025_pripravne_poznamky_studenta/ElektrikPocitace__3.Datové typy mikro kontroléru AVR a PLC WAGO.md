- ! Složené Datové struktury- asi to tam ani nebude 
- ! Konverze datového typu - Převod Intu na Long, String - Int atd
# Overview
- Proměnné / konstanty
- Typy
	- Lokální
	- Globální
	- Síťové Master/Slave -Jen v PLC
		- Jedeno PLC ji považuje za MASTER
		- Zbytek ji má jako SLAVE
# Konstanty / Proměnné
><font color="#ffff00">Kousek prostoru v operační paměti,</font> která má svojí velikost, kterou určuje datový typ
>Její <font color="#ffff00">hodnotu určuje až datový typ</font>
><font color="#ffff00">Pojmenovaný</font> kousek paměti

### Proměnné
- Jejich hodnota<font color="#ffff00"> se může měnit</font> 
- Je to část paměti, která je <font color="#ffff00">v paměti dat</font>
### Konstanty
+ Nelze konstantu přepsat za chodu programu.
+ Je část paměti, která je v <font color="#ffff00">paměti programu</font>
+ Jinak je ==stejná== jako [[#Proměnné]]
### Přístup k paměti
- Arduino má paměťové buňky rozdělené po 8 bitech.
- Každá buňka je přístupná pod svojí adresou
	- Adresa je jenom číslo nebo identifikátor buňky

---
## Typy ve Wiring
> Celo číselné
- Byte - celá čísla 8 bit
	- Stejný jako unsigned char
- Char - 1 byte
- Int  - 2 byte
	- Rozsah <font color="#ffff00">0 - 65 535</font> u unsigned a u signed <font color="#ffff00">-32 768 - 32 767</font>
- Long - 4 byte
> Logické
- Bool 1B
> Desetinné čísla
- float - 4B
- double - 4B <font color="#ffff00">V ARDUINU JE TO STEJNÉ jako float</font>
![[Pasted image 20250221105245.png]]
### Konstanty ve Wiring
true, false
HIGH - 1 - 5V
LOW - 0 -0V
OUTPUT - výstupní pin
INPUT_PULLUP - vstupní pro dig. hodnoty
INPUT - vstupní analog hodnoty

### Reprezentace znaku
> Znaky jsou <font color="#ffff00">reprezentovány pomocí čísla</font>
> Toto číslo <font color="#ffff00">náleží jednomu znaku</font> podle některé <font color="#ffff00">notace.</font> Třeba ASCII

#### ASCII
- 0 - 31
	- Řídící znaky
- 48 - 57
	- Čísla
- 65 - 90
	 - <font color="#ffff00">Velká písmena</font>
-  97 - 122
	- Malá písmena

### Pole
- @ Je to takzvaný složený datový typ
 - Kontejner hodnot
 - Je to <font color="#ffff00">datová struktura</font>, která ukládá množinu dat
 - int array[] = {1,2,3};
 - int array[5];
### Vlastní Class
- ! Nevím, jestli je potřeba
---
## Globální / Lokální
### Globální
- Mimo deklaraci funkce.
- Je přístupná ze všech metod, které jsou deklarované pro deklarací proměnné
### Lokální
- Je deklarovaná uvnitř funkce
- Jeji scope je jen v metodě nebo bloku kódu(for loop) kde vznikla
---
## Typy v PLC
- @ Datové typ v PLC jsou lokální, globální, síťové
> Logické
- <font color="#ffff00">BOOL</font>
> Bitové řetězce
- BYTE - 1B
- <font color="#ffff00">WORD -</font> 2B
  DWORD - 4B
> Celočíselné
- SINT/ USING - 1B
- INT/ UINT - 2B
- DINT/ UDINT - 4B
> Desetinné
- <font color="#ffff00">REAL</font> - 4B
> Text
- STRING - každý znak 2 B
> Časové úseky
- TIME - 4B
> Datumy
- DATE

# Include
- Datové typy ve Wiring a v PLC
- Složené datové typy
- Konverze datových typů