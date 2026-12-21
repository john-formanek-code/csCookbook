- @ Směrování je proces, při kterém se<font color="#ffff00"> hledá cesta mezi zařízeními.</font>
- Jsou 2 základní typy
	- [[#Statické směrování]]
	- [[#Dynamické směrování]]
- Router má<font color="#ffff00"> 2 základní protokoly</font>
	- Routed  :LiArrowBigRight: Posílání dat
	- Routing :LiArrowBigRight: Hledání <font color="#ffff00">optimální cesy do destinace</font>

![[4.Síťové prvky#Směrovací tabulka]]
# Statické směrování
- @ Jednoduchý tip směrovýní, kde jsou adresy síťí<font color="#ffff00"> zadány manuálně.</font>
- Nepočítají se optimální cesty, jen se posupuje podle<font color="#ffff00"> Směrovací Tabulky</font>
# Dynamické směrování
- @ Dynamicky se vytváří směrovací tabulka. A podle ní se určuje, jak data se budou data posílat.
- <font color="#ffff00">Routery se mezi sebou musí domlouvat</font>.
- Používají se <font color="#ffff00">Routing Protokoly</font>
- Je rozdělen na dva hlavní typy
	- [[#EGP]]
	- [[#IGP]]
![[Pasted image 20241119082129.png]]
### EGP
- Propojují <font color="#ffff00">velké poskytovatele internetu.</font>
- <font color="#ffff00">Autonomní systémy</font>
### IGP
- Používá se pro routování po <font color="#ffff00">normálních síťích</font>
#### Typy IGP protokolů
- Distance Vector
	- V pravidelných intervalech se rozesílají směrovací tabulky sousedním routerům.
	- Routery znají je k <font color="#ffff00">jakým síťím se můžeme dostat přes router</font>
- Link State
	- Pošle se směrovací tabulka sousedovi, jen pokud nastane změna na síťi
	- Zná celou topologii sítě
- Hybrid
	- Kombinace Link state a Distance Vector
 
#### Vlastnosti protokolu
- ! Administrative Distance - Jakou prioritu má tento protokol. Pokud se používá více routing protokolů. Použije se ten s nejnižší AD
- Metrika - Způsob, kterým se počíta metrika. <font color="#ffff00">Nižší je lepší</font>
- Doba konvergence - Čas za který se dozví celá síť, že se něco změnilo
#### RIP
- Routing Information Protocol
- <font color="#ffff00">Distance Vector</font> protokol
- ! Proprietární protokol - Napsat co to znamená
- Nenáročný na HW
- Bellman-Ford algoritmus
- @ Počítá<font color="#ffff00"> počet routerů</font> na cestě. To je pak <font color="#ffff00">výsledná metrika</font>.
#### ISIS
- Intermediate System Protocol
- <font color="#ffff00">Link State </font>protokol
- Dajkstras Algorithm
- Classless
- Router si dělá databázi o stavu síťě
- $ Hodí se pro velké sítě s hodně routery.
#### OSPF
- Open Shortest Path First
- Dijkstra algrithm
- Je to modernější [[#ISIS]]
- $ Link State Protokol
- Classless
- Má <font color="#ffff00">IPv4 a IPv6</font> implementaci
- Metrika 100000/bps
- @ Dvoustupňová hirearchii
	- Musí vždy být zadaná Area 0(Backbone Area)
	- Všechno oblasti se musí propojit, přes oblast 0.
	- Každá oblast má hlavní router a backup router
![[Pasted image 20250107082451.png]]
#### IGRP/EIGRP
- CISCO protokoly
- Používají DUAL protokol pro routování
- Classless
- Podpora <font color="#ffff00">VLSM</font>
	- Variable Length Subnet Mask
	- @ Je schopen vytvářet sítě s rozdílnou délkou masky
		- Jedna síť je pro 13 PC a druhá pro 64PC
	- <font color="#ffff00">Umožňuje snížit počet alokovaných adres</font>
- Není brutálně náročný na HW
- ! Složená metrika - Bandwidth, delay, reliability, load
- IGRP - <font color="#ffff00">nepoužívá se</font>

# NAT - Network Address Translation
![[4.Síťové prvky#NAT]]