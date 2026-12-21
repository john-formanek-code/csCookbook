# Síťové prvky
- @ Jsou to části sítě, ze které se skládájí počítačové sítě. Vše od kabelů, až po routery
- Hlavní dělení je na 
	- [[#Pasivní síťové prvky]] - Nepotřebují napájení
	- [[#Aktivní síťové prvky]] - Potřebují napájení
# Pasivní síťové prvky
- @ Jsou to prvky, které nepotřebují napájení a nepracují přímo s daty v síťi
- Dělají<font color="#ffff00"> fyziké propoje mezi prvky</font>
- Patří mezi ně
	- [[#Kabely]]
	- [[#Konektory]]
	- Rack
	- Patch Panel
## Kabely

---
## Konektory

---

# Aktivní síťové prvky
- @ Prvky, které potřebují napájení a <font color="#ffff00">pracují s daty.</font>
-  Patří mezi ně
	- [[#Repeater]]
	- [[#Hub]]
	- [[#Bridge]]
	- [[#Switch]]
	- [[#Router]]
	- [[#Gateway]]
	- [[#Internet Gateway]]
	- Síťová karta

## Repeater
- @ Zesiluje a tvaruje signál, který do něj přichází
- Pracuje na [[3.Referenční model ISOOSI a síťový model TCPIP#Fyzická|Fyziké úrovni]]
- Díky repeaterům se dá <font color="#ffff00">zvětšit maximální délka segmentu sítě</font>
- Latency desítky nanosekund
---
## Hub
- @ Krabička, která rozbočuje signál na všechny porty, kromě odesílacího
- Zesiluje signál jako [[#Repeater]]
- Pracuje na [[3.Referenční model ISOOSI a síťový model TCPIP#Fyzická|Fyziké úrovni]]
---
## Bridge
- @ Propojuje segmenty sítě, ne samostatné sítě 
- Pracuje na [[3.Referenční model ISOOSI a síťový model TCPIP#Linková|Linkové úrovni]]
- Je to <font color="#ffff00">softwarová záležitost</font>
### Jak pracuje
- <font color="#ffff00">Přeposílá data na druhý segment sítě</font>, pokud je příjemce na druhém segmentu sítě.
- O tom rozhoduje na základě [[#Cam taulka|Cam Tabulky]] 

- $ Jak funguje
> Při obdržení rámce zkontrouje adresu příjemce oproti [[#Cam tabulka|Cam Tabulce]] :LiArrowBigRight:
> Pokud záznam s příjemcem najde pošle na port a obnoví časovač 
> Pokud záynam s příjemcem nenajde pošle na všechny porty
> Při poslání rámce se se zapíše adresa odesílatele na bridge do tabulky
### Cam tabulka
- Content addressable memory
- @ Tabulka, ve které jsou uložená data o počítačích na segmentech.
- Obsahuje
	- Adresu - adresa příjemce
	- Port - na kterém portu bridge příjemce je
	- Čas - za jak dlouho se záznam smaže

| Výhody                 | Nevýhody                |
| ---------------------- | ----------------------- |
| Zmenšuje zatížení sítě | Softwarové řešení       |
| Zvětšuje velikost sítě | Latency 100 mikrosekund |

---
## Switch
- @ Switch se snaží vytvořit dvoubodové spoje mezi koncovými zařízeními.
- Je to <font color="#ffff00">hardwarová záležitost</font>
- Pracuje na [[3.Referenční model ISOOSI a síťový model TCPIP#Linková|Linkové úrovni]]
- Tvoří si [[#Cam tabulka|Cam tabulku]], do které ukládá kdo je na jakém portu

- $ Jak funguje
> Nejprve zkontroluje zda je adresa příjemce v CAM tabulkce :LiArrowBigRight:
> Pokud ano pošle data na port
> Pokud ne pošle data na všechny porty :LiArrowBigRight:
> Nakonec aktualizuje čas v CAM tabulku o adrese odesílatele

### Typy switchů
- Switch mají 3 základní typy
	- [[#Cut through]]
	- [[#Fragment Free]]
	- [[#Store & Forward]] - <font color="#ffff00">Jediný co se dnes používá</font>
#### Cut through
- Prehistorický switch
- $ Pracuje na principu zpoždění dat :LiArrowBigRight: rychlost sítě + doba hledání + doba přepnutí + rezerva.
	- Poté se data jednoduš pošlou na otevřený port 

| Výhody             | Nevýhody                                       |
| ------------------ | ---------------------------------------------- |
| Velmi malá latency | Nelze komunikovat zároveň přes více jak 1 port |
|                    | Šíří kolizní rámce                             |
|                    | Všechny porty musí mít stejnou rychlost sítě   |

#### Fragment Free
- $ Pracuje stejně jako [[#Cut through]], ale je schopen zjistít, že má rámec kolizi
 - <font color="#ffff00">Zkontroluje prvních 64 bajtů</font> rámce a vyhodnotí jestli rámec zaznamenal kolizi nebo ne.
 - ! Pořád propustí narušené rámce

| Výhody               | Nevýhody                                       |
| -------------------- | ---------------------------------------------- |
| Latency              | Nelze komunikovat zároven přes více jak 1 port |
| Nešíří kolizní rámce | Všechny porty musí mít stejnou rychlost        |
|                      | Šírí narušené rámce                            |

#### Store & Forward
- <font color="#ffff00">Dnes se používá</font>
- $ Dostane rámec :LiArrowBigRight:
	- $ Uloží rámec nebo skupinu rámců do paměti :LiArrowBigRight:
	- $ <font color="#ffff00">Zkontroluje patičku</font>. Tím zjistí jestli je rámec vpořádku :LiArrowBigRight:
	- $ Pošle data na port
- Do vyrovnávací paměti se <font color="#ffff00">alokují obdržené rámce</font>. Jsou 2 typy
	- Všechny porty mají <font color="#ffff00">fixní velikost</font>
	- Portům se <font color="#ffff00">přidává paměť, když dochází</font>

| Výhody                            | Nevýhody |
| --------------------------------- | -------- |
| Nešíří kolizní ani narušené rámce | Latency  |
| Může poslat rámec na více portů   |          |
| Síťtě mohou mít jinou rychlost    |          |
### Vlan switche
- Více v [[6.VLAN]]
- @ Je to virtuální rozhraní switche. Rozdělí switch na více switchů
- Rozsah 0 - 4094
	- 0 - Nepoužívá se
	- 1 - Každá adresa

### Výhody a nevýhody

| Výhody                                                    | Nevýhody |
| --------------------------------------------------------- | -------- |
| Při navázání dvojbodového spojení nemůže vzniknout kolize |          |
| Hardwarová záležitost                                     |          |

---
## Router
- @ Router slouží ke komunikaci mezi sítěmi a propojuje sítě mezi sebou
- Je to <font color="#ffff00">softwarová záležitost</font>
- Pracuje na [[3.Referenční model ISOOSI a síťový model TCPIP#Síťová|Síťové vrstvě]] :LiArrowBigRight: Pracuje s Pakety
- Propojuje sítě pomocí [[#Směrovací tabulka|Směrovací tabulky]] a používá k tomu [[#Směrování]]
- Pro přístup k internetu se používá [[#NAT]]
### Směrovací tabulka
- @ Je to tabulka, která říká, kam se mají jednotlivé pakety poslat.
- $ Směrovací tabulka se<font color="#ffff00"> prohledává od nejmenšího rozsahu po největší,</font> pokud <font color="#ffff00">nemá shoda, tak se ohlásí Network Unreachable. </font>
- Poslední záznam bývá :LiArrowBigRight: <font color="#ffff00">0.0.0.0 netmask 0.0.0.0 má adresu dalšího switch na trase(Gateway)</font>. V tomto případě je vždy shoda.
#### Příklad tabulky
- Network destination a netmask :LiArrowBigRight: Určuje rozsah adres, pro které platí tento záznam
- Gateway :LiArrowBigRight: On-Link znamená, že <font color="#ffff00">adresa je na kabelu</font>, který vede z routeru. Jina adresa je <font color="#ffff00">další router na trase.</font>

| Network destination | Netmask       | Gateway       | Interface    | Metric |
| ------------------- | ------------- | ------------- | ------------ | ------ |
| 127.0.0.0           | 255.0.0.0     | On-Link       | 127.0.0.1    | 331    |
| 255.255.255.0       | 255.255.255.0 | 127.0.0.1     | 127.0.0.1    | 331    |
| 0.0.0.0             | 0.0.0.0       | 192.168.218.1 | 192.168.1.49 | 25     |
### Směrování 
- Více o směrování [[7.Směrování|tady]]
- Rozděluje se na 2 základní typy
	- Statické :LiArrowBigRight: Správce zadává adresy manuálně
	- Dynamické :LiArrowBigRight: Používají se Routing Protokoly
### NAT
- @ Network Address Translation umožňuje přístup k internetu koncovým zařízením pod jinou IP adresou
- NAT <font color="#ffff00">přepisuje adresu odesílatele v hlavičce paketu</font>
	- Přepisy zaznamenává v CONTTRACK tabulce.
	- Komu má přeposlat data pozná podle předchozího portu.
- ! NAT neumožňuje příme navázání spojení s venkovním počítačem.
- Existuje jen v IPv4
- Přepis NATU se dělá po routování
#### Varianty NATU
- 1 : N
	- Všechny adresy se přepíšou na jednu public
- M : N 
	- Adresy se mapují jinak
- 1:1
	- Nepoužívá se 
#### SNAT
- @ Přepisuje Source IP adresy
- Používá se k připojování z privátní sítě do internetu
- Dělá se <font color="#ffff00">po routingu</font> 
#### DNAT
- @ Přepisuje Destination IP adresy
- Používá se k přísupu k chráněným serverům
- Dělá se <font color="#ffff00">předtím, než se provede routing</font>

---
## Gateway
- @ Je to server, který umožňuje komunikaci mezi sítěmi, které nemají stejný komunikační protokol. IPx - IP
- <font color="#ffff00">Běžně se nepoužívá</font>.
---
## Internet Gateway
- @ Je to server, který se používá pro filtrování, a jako proxy server
- Pracuje na [[3.Referenční model ISOOSI a síťový model TCPIP#Transportní|Transportní]] - [[3.Referenční model ISOOSI a síťový model TCPIP#Application|Aplikační úrovni]]
- Může <font color="#ffff00">modifikovat obsah datazu i odpovědi</font>.