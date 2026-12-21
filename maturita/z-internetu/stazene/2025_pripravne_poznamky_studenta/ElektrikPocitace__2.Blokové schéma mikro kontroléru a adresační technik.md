# Mikrokontrolér
- @ Mikrokontroler je miniaturní počítač, který má v sobě<font color="#ffff00"> integrované komponenty</font> jako procesor, paměti atd. 
- Je to <font color="#ffff00">integrovaný obvod</font>
- Používají se na<font color="#ffff00"> ovládání elektronických součástek</font>(motorů, displayů)
- Tyto počítače většinou nemají věci jako USB porty, Wifi atd
- $ Používá se pro specifické úkoly

| Mikrokontroler             | Mikroprocesor          |
| -------------------------- | ---------------------- |
| Arduino                    | Normální počítače      |
| Nevyžaduje další periferie | Potřebuje RAM, GPU atd |
| Harward Architecture       | Von Neuman             |

> <font color="#ffff00">Jednočipový počítač</font>, který se dá programovat

**Rozdělují se podle:**
- Architektury
	- [[1.Základní deska PC, CPU, RAM, BIOS, Setup#Von neuman|Von Neuman]]
	- [[1.Základní deska PC, CPU, RAM, BIOS, Setup#Harvardská architektura| Harvard]]
	- Rozdíl je v tom, že [[1.Základní deska PC, CPU, RAM, BIOS, Setup#Von neuman|Von Neuman]] má <font color="#ffff00">společnou paměť pro program a data</font> a [[1.Základní deska PC, CPU, RAM, BIOS, Setup#Harvardská architektura|Harvard]] má <font color="#ffff00">paměť programu a dat oddělenou</font>
- Velikosti Instrukční sady
	- RISC - Používá Arduino
	- CISC
- Práce s operandy
	- Zásobníková - Zastaralé
	- Střadačová - Zastaralé
	- <font color="#ffff00">Registrová</font>
		- Operandy se <font color="#ffff00">ukládají do registrů</font>
		- Procesory se liší velikostí a počtem registrů

**Integrované komponenty**
- CPU
- RAM
- ROM
- I/O
---
# Blokové schéma
> Tohle schéma používá Arduino Uno - ATmega328P

**Program Counter**
- Je 14bitový. Díky tomu může adresovat 16 000 buněk [[#Flash]] paměti

![[Pasted image 20250319093903.png]]

---
# Paměť v Arduinu
- Každý mikrokontroler to má jinak
- Paměť je to <font color="#ffff00">místo, kde se uchovávají data</font>
- Je <font color="#ffff00">rozdělena do menších částí, které se dají adresovat</font>(8bit)
	- Můžeme si představit, jako <font color="#ffff00">2 rozměrné pole</font>
> Arduino má 3 základní paměti
> - [[#FLASH]]
> - [[#SRAM]]
> - [[#EEPROM]]
## Paměť programu
- @ V této paměti je nahrán program, který má mikrokontroler spouštět. 
- Je <font color="#ffff00">nevolatilní</font>
- Většinou <font color="#ffff00">je větší než paměť dat</font>

## Paměť dat
- @ Paměť do které se ukládají proměnné, které se používají za běhu programu.
- <font color="#ffff00">Volatilní</font> paměť
- Menší <font color="#ffff00">než paměť program</font>
#### Flash
- @ Paměť kde je <font color="#ffff00">uložen program a zavaděč</font>
- ROM
- Nevolatilní
- <font color="#ffff00">32 KB</font>
- ! U některých mikrokontrolerů se může používat jako EEPROM pro ukládání dat přes výpadky elektřiny
	- WEMOS
#### SRAM
- @ Paměť dat programu je volatilní
- <font color="#ffff00">Ukládají se sem proměnné</font>
- 2KB
#### EEPROM
- @ Je to paměť <font color="#ffff00">vyhrazená pro data programu,</font> ale je nevolatilní
- <font color="#ffff00">Omezený počet zápisů</font>
- 1KB
# Přístup k paměti 
- Existuje několik typů přístupu k paměti 
- Indexování
- Pointer
- Nepřímá adresa
- Bitová adresa
# Include
- Blokové schéma mikrokontroleru ATMega
	- Základní prvky popsat
- Paměťové oblasti mikrokontroleru
	- Při vytvoření proměnné se udělá kousek prostoru, která jsme pojmenovali
		- Přistupujeme přes jméno proměnné
	- Indexovaní
		- Array
		- Přístup přes index
	- Pointer - Přímá adresa
		- Pointer říká, že adresa začíná zde. Ještě je potřeba vědět, jak dlouhý je datový typ
	- Nepřímá adresa
		- Informace je v registru.
		- Přistupujeme k proměnné přes registr
	- Bitové adresování - Způsob adresování jednotlivých bitů
		- Přístup na byte přes normální adresovací způsoby
		- Toto neumí všechny mikrokontrolery
		- Také bit může být pojmenován. :LiArrowBigRight: CS21, CS20, CS22. Toto je jen pro dopředu rezervované sektory a přistupuje se registr
	- Adresační techniky a příkaldy