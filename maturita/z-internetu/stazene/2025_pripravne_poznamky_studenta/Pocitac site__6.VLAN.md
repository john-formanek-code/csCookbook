# Co to je
- VLAN - <font color="#ffff00">Virtual Local Area Network - Virtuální síť místního rozsahu</font>
- @ Je to způsob, kterým jsme schopni logicky rozdělit zařízení na [[3.Referenční model ISOOSI a síťový model TCPIP#Linková|L2]]. Rozděluje switch na více virtuálních switchů.
- Rozdělí switch na<font color="#ffff00"> více Broadcastových domén</font>
	- Broadcastová doména říká, <font color="#ffff00">jaká zařízení dostanou paket při broadcastu</font>.
- $ Používá se pro vytvoření více síťí v jednom switchi a kvůli bezpečnosti
### Rozsahy VLAN
- Celkový <font color="#ffff00">rozsah VLAN je od 0 - 4095</font>
- VLAN 0, 4095 :LiArrowBigRight: Rezervované VLAN. Nelze použít
- VLAN 1 :LiArrowBigRight: Je základní VLAN, do které <font color="#ffff00">patří všechny porty</font>. Nelze editovat nebo smazat.
- VLAN 2 - 1001 :LiArrowBigRight: Normální rozsah VLAN
- VLAN 1002 - 1005 :LiArrowBigRight: Rezerováno pro FDDI
- VLAN 1006 - 4094 :LiArrowBigRight: Rozšířený rozsah VLAN
----
# Přiřazování
- @ Přiřazování VLAN portu je způsob, kterým rozhodneme, jaký VLAN číslo má port použávat.
- Jsou <font color="#ffff00">2 základní typy přiřazování</font> [[#Statické]] :LiCross: [[#Dynamické]]
## Statické
- @ Administrátor manuálně přiřadí portu VLAN číslo, které se nemění
- <font color="#ffff00">Velmi jednoduché</font>
- $ Optimální pro místa, kde se <font color="#ffff00">nemění zařízení moc často</font>
## Dynamické
- @ Switch dynamicky přiřazuje portům VLAN, podle pravidel
- Portu může přiřadit VLAN pomocí 
	- Autentikace
	- IP adresy
	- MAC adresy

| Výhody             | Nevýhody   |
| ------------------ | ---------- |
| Zvýšená bezpečnost | Komplexita |
| Flexibilita        |            |

#### Autentikace
- @ Když se zařízení připojí k portu je mu přiřazena dynamická VLAN a očekává se autentikace.
- Většinou se používá <font color="#ffff00">Authentikační server</font>, který rozhodne jestli se uživatel přihlástil a do <font color="#ffff00">jaké VLAN patří</font>.
	- RADIUS server
#### IP a MAC adresy
- @ Číslo je přiřazeno pomocí MAC nebo IP adresy
- <font color="#ffff00">Jednoduchý, ale méně zabezpečený systém</font>
---
# Propojování Switchů
- @ Vlany umožňují propojit více switchů s VLANy
- Jsou 2 způsoby propojení protů switchů pomocí VLAN 
	- Access
	- Trunk
- Pokud switche <font color="#ffff00">nemají stejnou konfiguraci portu</font>, přiřazuje se způsob komunikace pomocí této tabulky.
![[Pasted image 20250304094236.png]]
## Access
- @ Access umožňuje přenos <font color="#ffff00">pouze </font>1 VLAN na jednom kabelu mezi switchi.
- Pokud mezi switchi chceme <font color="#ffff00">propojit 8 VLAN</font> budeme potřebovat<font color="#ffff00"> 8 kabelů</font>, které propojí každou VLAN.
- $ Vhodné pro propojení<font color="#ffff00"> koncového zařízení</font> se switchem.
## Trunk
- @ Trunk je způsob, při kterém více VLAN sdílí jeden kabel
- Trunk porty potřebují přidat <font color="#ffff00">rámcům Tag.</font> Těmto rámcům se říká, že jsou<font color="#ffff00"> tagged</font>
![[Pasted image 20250304093825.png]]
- Každý TRUNK port má <font color="#ffff00">Native VLAN</font>
	- Native VLAN říká, že pokud rámec <font color="#ffff00">není Tagged bude používat Native VLAN.</font>
	- ! Pokud se <font color="#ffff00">posílají data po Native VLAN číslu</font>, tak se <font color="#ffff00">rámec netagguje</font>
----