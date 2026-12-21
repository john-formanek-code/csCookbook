# ISO/OSI
- @ Je to první model, který udělal <font color="#ffff00">koncept</font>, podle kterého by se mohla řešit komunikace mezi počítači.
- <font color="#ffff00">Hirearchický model</font> :LiArrowBigRight: Každá vrstva má právě jednu nadřízenou a podřízenou
- Vrstevný model :LiArrowBigRight: Velký problém je rozdělen na několik menších
- Referenční :LiArrowBigRight: Nověješí modely odkazují na tento model
- OSI :LiArrowBigRight: Open System Interconnection
- ISO :LiArrowBigRight: International Organization for Standardization
- Rozděluje komunikaci do [[#Vrstvy v ISO OSI|7 Vrstev]]
## Co říká koncept ISO/OSI?
- Jak se propojí PC
- Jak se budou data posílat
- Jak a co bude v hlavičce dat
- Jak se komunikuje mezi síťěmi
- Jak zajisťit spolehlivost přenosu
- Jak zajistí aby data měla stejný význam všude
- Atd
# Vrstvy v ISO OSI
- @ Celý model se dělí do 7 vrstev. Každá vrstva řeší něco jiného.
- Vrstva obsluhuje <font color="#ffff00">vrstvu pod ní a je obsluhována vrstvou nad ní.</font>
## Fyzická
- @ Nejnižší úroveň. Zajišťuje fyzické propojení počítačů.
- Zařízení pracující na této úrovni <font color="#ffff00">nerozumí obsahu dat</font>.
- Data na této vrstvě jsou<font color="#ffff00"> bity</font>
#### Zařízení
- [[4.Síťové prvky#Repeater|Repeater]]
- [[4.Síťové prvky#Hub|Hub]]
---
## Linková
- @ Linková vrstva zajišťuje <font color="#ffff00">bezchybnou komunikaci vně jedné sítě</font>.
- Stará se o <font color="#ffff00">posílání dat do fyzického média</font> a příjimání dat z něj. 
	- Aby síť nebyla přehlcená
	- Spolehlivost přenosu
- Na linkové vrstvě jsou definovány [[2. Přístupové metody k médiu]]
- <font color="#ffff00">Komunikuje se pomocí </font> [[#Rámec|rámců]]  
#### Rámec
- Hlavička :LiArrowBigRight: MAC adresa příjemce a odesílatele
- Data
- Patička :LiArrowBigRight: Frame Check Sequence - Kontroluje jestli je rámec vpořádku 
#### Rozdělení
- <font color="#ffff00">MAC - Medium Access Control</font> :LiArrowBigRight: Adresování a přístup k médiu
- <font color="#ffff00">LLC - Logical Link Control</font> - Kontrola rámců
#### Zařízení
- [[4.Síťové prvky#Bridge|Bridge]]
- [[4.Síťové prvky#Switch|Switch]]
---
## Síťová
- @ Síťová úroveň zajišťuje komunikaci mezi sítěmi
- Síťová vrstva používá [[#Paket|Pakety]]
- Stará se o <font color="#ffff00">vybírání cest pro pakety</font> :LiArrowBigRight: [[7.Směrování]]
#### Zařízení
- [[4.Síťové prvky#Router|Router]]
- Speciální L3 Switche
#### Paket
- Hlavička - Index, IP adresa příjemce a odSíťováesílatele
- Tělo
## Transportní
- @ Transportní vrstva zajišťuje spolehlivý přenos dat. Posílá <font color="#ffff00">oznámení o správném doručení dat a o chybě.</font>
- Zajišťuje <font color="#ffff00">segmentaci dat</font>
	- Rozdělení bloku dat na menší, které se mohou poslat po síťi
- Pracuje se segmenty
- ! Né vždy všechny data musí dojít všechna :LiArrowBigRight: Video stream
- $ Tato úroveň je řízena OS
### Způsoby připojení
- Connection less :LiArrowBigRight: Data se pošlou a už se neposílá správa o doručení.
- Connection Oriented Service :LiArrowBigRight: Očekává se správa o doručení.
---
## Relační
- @ Navazuje a ukončuje spojení s PC.
- Stará se o <font color="#ffff00">authentikaci a zabezpečení</font>
---
## Prezentační
- @ Prezentační úroveň se stará o formátování dat, pro aplikační úroveň
- Překládá data, tak aby na <font color="#ffff00">obou koncích znamenala to stejné</font>
- <font color="#ffff00">Komprese dat</font>
- <font color="#ffff00">Šifrování</font>
---
## Application
- @ Komunikační rozhraní pro aplikaci.
---
# TCP-IP
- @ TCP-IP je to soubor protokolů, které říkají jak se budou data <font color="#ffff00">adresovat, přenášet, směrovat a přijímat.</font>
- <font color="#ffff00">Popisuje celou komunikaci po síťi</font>
- Hlavní protokly jsou TCP a IP
# Vrstvy TCP/IP
## Network Interface
- @ Nejnižší vrstva v TCP/IP, která definuje, jak se dat mají přenášet po přenosovém médiu.
- ????Vrstva je prázdná???? Řeší až routování atd
- Je zodpovědný za <font color="#ffff00">přenost dat mezi dvěma zařízeníma</font> 
- Představuje [[#Fyzická|Fyzickou]] a [[#Linková|Linkovou]] úroveň v ISO OSI
## Internet
- @ Definuje, jak by měla probíhat <font color="#ffff00">komunikace mezí sítěmi a posílání paketů</font>
- <font color="#ffff00">Routování a adresování</font>
- Představuje [[#Síťová|Síťovou úroveň]] v ISO OSI
## Transport
- @ Je zodpovědný za <font color="#ffff00">End-to-End</font> komunikaci po síťi.
- Zajišťuje <font color="#ffff00">kontrolu toku dat a jejich bezchybovost</font>
- Může dělat jak spolehlivý, tak taky nespolehlivý přenost
- Představuje [[#Transportní]] vrstvu v ISO OSI
## Application
- @ Zajišťuje přístup aplikace k síťi.
- Formátování, Authentikace
- Představuje [[#Relační]], [[#Prezentační]] a [[#Application|Aplikační vrstvu]] v ISO OSI

# ISO-OSI vs TCP-IP

| ISO - OSI                                                    | TCP-IP                                                                            |
| ------------------------------------------------------------ | --------------------------------------------------------------------------------- |
| Je to spíše koncept, který se neimplementuje v celé své míře | Je to standard, který se používá a říká jak přesně sa data mají přenášet po síťii |
| Není moc praktický                                           | Je praktický a proto se také používá                                              |
| 7 Úrovní                                                     | 4 úrovně                                                                          |
