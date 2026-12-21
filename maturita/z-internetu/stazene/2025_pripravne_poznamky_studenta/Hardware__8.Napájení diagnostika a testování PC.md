
# Zdroje
- @ Část počítaře, která mění střídavé napětí na stejnosměrné, které se používá v PC.
- Hlavní napětí, která se používají jsou <font color="#ffff00">3.3V, 5V a 12V</font>
- Jsou 2 Typ zdrojů
	- Klasické - Napájecí kabely vychází přímo ze zdroje a nedají se měnit
	- Modulární - Není třeba použít všechny kabely od zdroje. Kabely se dají libovolně připínat o odepínat
![[Pasted image 20250304114228.png]]
- Počítačový zdroj ovlivňuje <font color="#ffff00">stabilitu</font> počítače
	- Při <font color="#ffff00">nedostatečném výkonu může počítač přestat fungovat</font>
- Staré zdroje byly typu [[#AT]] dnešní jsou typu [[#ATX]]
## AT
- @ Starý model, který má vypínač v silové části zdroje
## ATX
- @ Nový model
- Je ovládáná <font color="#ffff00">elektronickým přepínačem</font>, takže zdroje n<font color="#ffff00">elze zapnout(standartně) bez základní desky</font>
- Má podporu low power modu
## Konektory na zdroji
- Napájení AT desky
![[Pasted image 20250304115312.png]]
- Napájení ATX 20+4 pin
![[Pasted image 20250304115330.png]]
- Molex - Periferie
![[Pasted image 20250304115351.png]]
- SATA
![[Pasted image 20250304115401.png]]
- Disketová mechanika 
![[Pasted image 20250304115429.png]]
- Procesor
![[Pasted image 20250304115453.png]]
- GPU 
![[Pasted image 20250304115502.png]]
----
# Záložní zdroje
- @ Záložní zdroj nebolu UPS slouží k <font color="#ffff00">poskytnutí elektriky i když je výpadek</font>.
- Součástí UPS
	- AC/DC měnič :LiArrowBigRight: Dobíjení baterie
	- DC/AC měnič :LiArrowBigRight: Z baterie do PC
	- Baterie
- $ UPS Se používají ve
	- Zdravotnictví
	- Serverech
	- Důležitých počítačích
	- Zabezpečení
- Jsou 3 základní typy
- <font color="#ffff00">Filtry UPS</font>
	- Podpětí
	- Přepětí
	- Krátkodobé vysoké napětí
	- Rozdíl frekvence
	- Šum
- ! Pro zajištění dlouhodobého napětí jsou potřeba motorgenerátory
## Off-line UPS
- @ Nejjednoduší typ UPS
- Na vstupu má filtry, který korigují napětí
	- Pokud nelze korigovat výkyvy, přepne se na baterku

| Výhody | Nevýhody                                    |
| ------ | ------------------------------------------- |
| Cena   | Delší doba přepnutí                         |
|        | Není automatická regulace napětí na výstupu |
![[Pasted image 20250304120623.png]]
## Line-Interactive UPS
- @ Vylepšená verze offline UPS
- Je schopen <font color="#ffff00">vyrovnávat napětí na výstupu</font>
	- Ne každý UPS zvládne zvyšovat i snižovat zároveň

| Výhody          | Nevýhody    |
| --------------- | ----------- |
| Regulace napětí | Trochu cena |
| Filtrace napětí |             |
| Čas přepnutí    |             |

![[Pasted image 20250304120802.png]]
## On-line UPS
- @ Nejlepší UPS.
- Jsou<font color="#ffff00"> vždy připojeny přes baterii</font>
- Baterie je neustále dobíjena

| Výhody           | Nevýhody              |
| ---------------- | --------------------- |
| 0 doba přepnutí  | Cena                  |
| minimální rušení | Nutnost měnit baterie |
![[Pasted image 20250304121139.png]]
# Benchmarky a diagnostika
- @ Diagnostické programy slouží k zjištění HW konfigurace a stavu senzorů, zjištění informací o Systému, test stability atd
- @ Benchmarky slouží k zjištění výkonu a zátěže komponentů. Tyto data srovnávat s odstatními
- AIDA64 Extreme
	- Přehled HW a Benchmarky
	- Data o teplotách, ventilátorech
- SiSoftware SANDRA
	- <font color="#ffff00">Více ukazatelů a benchmarků než AIDA64 </font>
	- Benchmárky na vše
- CPU-Z a GPU-Z
	- <font color="#ffff00">Detailní informace o CPU a GPU</font>
- HWInfo64 
	- Informace o HW PC
- HD Tune, AS SSD Benchmark
	- <font color="#ffff00">Monitorování diku</font>
- 3D MARK
	- <font color="#ffff00">Testování výkonu grafických karet</font>
	- Dostanete na konci body