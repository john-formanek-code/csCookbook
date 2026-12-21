# Details
- Připojují se přes [[4.Rozšiřující karty PC#Grafická karta|Grafickou kartu nebo video adaptér]]
	- GK převede data k zobrazení na signály pro zobrazovací zařízení
- Používají aditivní míchání barev [[#RGB]]

## CRT - Cathode RayTube
- Obraz vznikne díky elektronových paprscích ze elektronových děl, které jsou vychylovány cívkami
- Paprsky dopadnou přes masku stínítka ne luminofory a ty rozzáří se červeně, modře nebo zeleně
	- Maska je děrovaná folie která odděluje a nasměrovává paprsky pro jednotlivé limunofory
	- Luminofor je látka která po dodání energie vyzařuje světlo
- Možná stínítka
![[Pasted image 20240908192202.png]]
- Jednotlivé limunofory oko nezachytne kvůli jejich velikosti
- Různé kombinace intenzity složek vznikají jiné barvy
#### Výhody
- Ostrý obraz
- Vysoký kontrast
- Životnost
- Barvy
#### Nevýhody
- Škodlivé záření
- Hmotnost
- Spotřeba energie
## LCD - Liquid Crystal Display
- zadní panel dělá světlo -> to prochází lineárním polarizačním filtrem -> prochází 2 elektrodami z vodivého skla mezi kterými jsou tekuté krystaly, které otáčí světlo -> druhý polarizační filtr s opačnou polarizací
- Podle toho jak moc krystaly otočí světlo tolik se ho dostane z monitoru
- LCD mají velký response time oproti [[#CRT]] as 20 ms
![[Pasted image 20240908194201.png]]
- Tekuté kristaly
	- Látky, které jsou kapalné, ale jsou uspořádány jako pevné látky
	- Mají 3 uspořádání
		- Symektické
		- Nematické
		- Cholesterické
			![[Pasted image 20240908194132.png]]
### Rozdělení
- Reflektivní / transmitivní
- Aktivní / pasivní
### Podsvícení
- CCFL 
	- Už se nepoužívá
	- Nerovnoměrné rozsvícení
- LED
	- Úspora energie a lepší životnost
### Zkreslení obrazu u rozlišení
- Při nižším rozlišení se body musí rozpočítat (nativní 1024x768 -> 800x600 se musí přepočítat)
- Protože tyto čísla nemají mezi sebou celočíselný poměr tak dochází ke zkreslení obrazu
### Výhody
- Ostrost
- Jas
- Spotřeba energie
### Nevýhody
- Odezva
- Kontrast
- Barvy
	- Nejsou schopny udělat všech 16.7 mil barev
- Vadné pixely
## Plazma - Plasma Display Panel
- Každý pixel má 3 subpixely pro každý barevné kanál jeden
- Plazma vydává UV záření, které dopadá na scintilátor
	- To díky ionizaci rozsvítí zařízení
### Výhody
- Jas a kontrast
- Zorný úhel
- Odezva
- Barvy
### Nevýhody
- Statický obraz se může vypálit do obrazu
- Odraz panelu kvůli skleněnému display
- Spotřeba
## OLED - Organic light-emitting diode
- Mezi průhlednou anodou a zadní kovovou katodou jsou organické látky
- Když se přivede proud do vyzařovací vrstvy tam se vyvolají kladné a záporné nabáje a ty dělají světlo
- Je to navrženo tak aby se střetlo co nejvíce nábojů. Jen díky tomu vidíme dost světla

- Má dva druhy 
	- S pasivní matricí PMOLED
	- S aktivní matricí AMOLED
		- Složitější, dražší, menší odezva a spotřeba a vyšší Refresh rate

### Výhody
- Malá odezva (desítky mikrosekund)
- Pozorovací úhel
- Hmotnost
- Spotřeba
### Nevýhody
- životnost buněk
- Voda škodí organickým látkám v display
- Nesvítí moc


## E-papír
- Odráží světlo jako normální papír
- Nepotřebuje elektřinu k zobrazení textu
- Používá se ve čtečkách
---
- Skládá se z milionů kapsulí
- Každá kapsule má opačně navité bílé a černé částice
- Pro dostažení barev jsou potřeba filtry
![[Pasted image 20240922162000.png]]
![[Pasted image 20240922162006.png]]



## LCD projektory
> Obsahuje 
> - tři LCD (Red, Green, Blue)
> - Dichroické zrcadlo -> to je schopno propouštět světlo v závislosti na vlnové délce
> - Projekční lampu
> - Optický hranol

---
**Princip**

	Na displaye je přivedeno světlo od projekční lampy
	Pomocí dichroických zrcadel se oddělí jednotlivé barevné kanály
	Každý display propustí jinou barvu a jas
	Díky Optickému hranolu jsou barvy spojeny v jeden obraz

---
### Výhody
- Hlučnost
- Ostrost a jas
### Nevýhody
- S počtem hodin klesá kvalit zobrazení
- Viditelný rastr
- Ostrost a jas
---
![[Pasted image 20240930223212.png]]
## DLP projektory
> Obsahuje
> - [[#DMD čip]]
> - Kotouč s barevnými filtry
> - Projekční lampa

---
**Princip**

	Na zrcátka svítí projekční lampa přes kotouč s barevnými filtry, které se mění rotací kotoče
	Zrcátka se naklánějí a tím se světlo odráží přes objektiv na plátno
	Nakloněná zrcádka odrážejí světlo do "pohlcovače světla" a tím ovlivňují jas

### DMD čip
- Čip s tisíci zrcátky, každé pro jeden pixel
- Zrcátka se mohou naklánět(cca o 10°)
---
![[DLP_Projektor_Obrazek.png]]
### Výhody
- menší rozměry
- méně viditelný rastr
- Vyšší kontrast
### Nevýhody
- Hlučnost
- Duhový efekt - možnost se zbavit technologii 3DLP
- Potřebuje silnější zdroj světla než [[#LCD projektory]]

## CRT projektory
> Používá se jen u projekčních sálů
> Tři nezávislé obrazy s vysokým kontrastem
> Každá barva má svůjí trubici na zobrazení

### Výhody
- Kontrast
- Kvalita
- Spolehlivost
- Barvy
### Nevýhody
- Hmotnost
- Rozměry
- Oblast použití

## Další technologie Projektorů
- LED
- LCoS
## 3D Projekce
> Pasivní 3D projekce je o brýlích s opačně orientovanými polarizačními filtry
## RGB
- Základní barvy Red, Green, Blue
- Sčítání barevných složek se vytváří intenzivnější světlo
### Gamut
- Říká jaké barvy jsme schopni zobrazit správně
- Ostatní barvy zobrazíme přibližně
![[Pasted image 20240908185717.png]]