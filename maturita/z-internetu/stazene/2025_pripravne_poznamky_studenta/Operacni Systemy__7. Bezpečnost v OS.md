- @ Bezpečnost je soubor opatření, která mají zamezit <font color="#ffff00">přístupu třetí strany, a aby počítač fungoval bez obtíží a tak jak má</font>
- <font color="#ffff00">Není to jen antivirus</font>
# Dělení
- Bezpečnost se dělí na <font color="#ffff00">Hardwarovou</font> a <font color="#ffff00">Softwarovou</font>
	- Hardwarová
		- Zabezpečení pomocí <font color="#ffff00">fyzického zařízení</font>
	- Softwarové
		- Zabezpečení pomocí<font color="#ffff00"> softwaru, který běží na systému</font>
## Hardwarová bezpečnost
- @ Hardwarová bezpečnost může chránit PC od všeho mezi podpětím elektriky, až po útoky po síťi.
- Prvky Hardwarové bezpečnosti jsou
	- [[#UPS]]
	- [[#2 Zdroje]]
	- [[#Zamezit fyzický přístup]]
	- [[#RAID]]
	- [[#Setup + Hestlo]]
	- [[#Secure Boot]]
	- [[#Firewall]]]
### UPS
- Uninterruptable Power supply
- Chrání pc před<font color="#ffff00"> výpadkem proudu, přepětím atd</font>
### 2 Zdroje
- Chrání PC před <font color="#ffff00">selháním zdroje.</font>
- $ Používá se hlavně v serverech
### Zamezit fyzický přístup
- Pokud se k pc <font color="#ffff00">nikdo nedostane, tak se zamezí mnoha útokům</font>
- $ Zamknout do skříně, elektrická mříž
### RAID
- [[3.Úložná zařízení#RAID]]
- Redundant Array of Independent Disks
- Chrání PC <font color="#ffff00">před selháním disku</font>
### Setup + Heslo
- Chrání PC, před tím, že uživatel <font color="#ffff00">nebude moct přenastavovat základní chování PC</font>
### Secure Boot
- Chrání PC,<font color="#ffff00"> před bootováním z externích medii.</font>
- Nelze nabootovát z flash disku
### Firewall
- @ Zařízení, které filtruje to co se děje na síťi.
- <font color="#ffff00">Funguje jako antivirus pro síť</font>
- Je to nejlepší <font color="#ffff00">First Line of Defence</font>
- Výhody
	- Jedno zařízení může sloužit, jako firewall pro celou síť
- Nevýhody
	- ! Nelze filtrovat jednotlivé aplikace
	- <font color="#ffff00">Většína filtruje směr IN a ne OUT</font>
---
## Softwarová bezpečnost
- @ Softwarovou bezpečnost zajišťuje aplikace, která běží na počítači
### Antivirus
- @ Antivirus je program, který skenuje počítač a ostatní programy po podezřelých patternech, kterými se vyvolávají útoky na PC. Hledá viry
- ! Na počítači by měl být jen 1 antivirus, jinak se budou mezi sebou bušit
- Způsoby detekce
	- Skenování soboru po infikovaných souborech
	- Porovnávání souborů a aplikací oproti<font color="#ffff00"> databázi virů</font>
	- Heuristická analýza
		- Může najít i dosud <font color="#ffff00">neznámý virus</font>
		- <font color="#ffff00">Analýzuje kód</font> po známých paternech používaných virusy
		- <font color="#ffff00">Zkouší aplikace na virtuálním počítači</font>
#### Virus
- @ Program, který se šíří nezávisle na uživateli
- Chce <font color="#ffff00">omezit provoz PC</font>
- <font color="#ffff00">Ukrást data</font>
### Software Firewall
- Stejné jako HW [[#Firewall]] 
- Je schopen <font color="#ffff00">blokovat jednotlivé procesy a aplikace</font>
---
### Uživatelské účty a skupiny
- @ Všichni uživatelé by<font color="#ffff00"> neměli mít právo instalovat aplikace atd</font>
- Přihlašování do účtů pomocí
	- <font color="#ffff00">Biometrie</font>
	- Hardwarových klíčů
- Skupiny slouží k <font color="#ffff00">autorizaci akcí vakonanou uživatelem</font>
#### Přihlašování do OS
- Windows Login
- Active Directory
	- Pgina
- Hardware keys
- Biometrics

### Bitlocker
- @ Bitlocker chrání data při vytažením disku z PC.
- Je to <font color="#ffff00">encryptuje disk</font>
### Žurnálování
- @ Ochrana před korupcí dat při práci se soubory
- [[8. Souborové systémy, oprávnění v různých OS#Žurnálování|Žurnálování]]
### Oprávnění v FS
- @ Pomocí oprávnění, lze <font color="#ffff00">odepřít přístup k souborům</font>, jen některým uživatelům.
# Pravidla pro používání PC
- @ Seznam věcí, kterými by se měli všichni uživatelé řídit, aby se<font color="#ffff00"> minimalizoval riziko napadení </font>PC a <font color="#ffff00">nebyla omezena funkčnost</font>
- Systém musí být <font color="#ffff00">aktualizovaný</font>
	- Pan bílek nesnáší <font color="#ffff00">automatické aktualizace</font>
- Zapnout a kontrolovat <font color="#ffff00">koncovky souborů</font>
	- pozvankaNaMaturak.png.exe <font color="#ffff00">je velký špatný</font>
- <font color="#ffff00">Neotevíráme neznáme soubory, aplikace, web stránky, emaly</font>
- Nastavený antivirus 