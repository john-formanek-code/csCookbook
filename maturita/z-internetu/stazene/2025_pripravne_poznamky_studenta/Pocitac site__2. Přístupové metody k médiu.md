- @ Přístupové metody jsou způsoby, podle kterých se <font color="#ffff00">budou data posílat</font> na sdílené medium. 
- ! Problém na sdíleném médiu je ten, jak vyřešit, když chtějí 2 zařízení vysílat ve stejný moment
- Snaží se řešit [[#Kolize]] na médiu
- Definované na L2
	- Subvrstva MAC - Media Access Control
# Kolize
- @ Kolize nastává, když 2 počítače posílají data na médium, ve stejnou chvilku a hodnota kteréhokoliv bitu se změní z 1 na 0 nebo 0 na 1.  
- Kolize <font color="#ffff00">nejčastěji se stává v datové části rámce</font>, ale může <font color="#ffff00">být i v hlavičce.</font>
- ! Pokud kolize nastává, vždy v prvních 64 bajtech rámce. Pokud nastane později zařízení jsou špatně nakonfigurovaná. Této kolizi se říká late collision
	- Při prvních 64 bajtech mají všechny zařízení dost času zkontrolovat, jestli někdo neposílá data.
---
# Dělení přístupových metod
- Deterministické :LiCross: Nedeterministické
	- Deterministické - <font color="#ffff00">Víme před posláním dat</font>, jak dlouho bude trvat příjemci data obdržet
	- Nedeterministická - <font color="#ffff00">Nejsme schopni určit</font>, za jak dlouho data přijdou.
## Deterministické metody
### Token
- @ Metoda, při které se posílá mezi jednotlivými počítači token, který říká jestli počítače mohou posílat nebo ne.  
- $ Je implementovaný v topologiích Token Ring, FDDI, Token Bus
- Používá se v průmyslu, protože je <font color="#ffff00">zaručená maximální odezva</font>.
#### Jak funguje
1. Po síťi se <font color="#ffff00">posílá prázdný token</font> :LiArrowBigRight: Rámec.
2. Pokud počítač dostane prázdný token a chce posílat. <font color="#ffff00">Vyplní token a pošle vyplněný token</font>
3. Pokud token je vyplněný a počítač <font color="#ffff00">není příjemce,</font> <font color="#ffff00">pošle token dál</font>.
4. Až příjemce dostane vyplněný token. Pošle odesílateli <font color="#ffff00">potvrzení přijetí.</font>
5. Až odesílatel dostane potvrzení o přijetí<font color="#ffff00"> pošle prázdný token</font>.
#### Síťový monitor
- @ Počítač v síťi, který kontroluje funkčnost sítě.
- Je to počítač s <font color="#ffff00">nejvyšší IP adresou</font>
- $ Stará se o generování token, vyprázdní rámec pokud se příjemce i odesílatel vypnou.
---

#### FDDI
- @ Je to přístup k médiu, který dědí z Token Ringu
- Fiber Distributed Data Interface
- Deterministická
- Stejná <font color="#ffff00">logická a fyzická topologie</font>
- <font color="#ffff00">Používá se s optickými vlákny</font>
- Obsahuje 2 Token Ringy v sobě a <font color="#ffff00">druhý okruh slouží jako backup</font>
- $ Používá se jako Backbone network
#### Problémy

| Problém                         | Řešení                                                        |
| ------------------------------- | ------------------------------------------------------------- |
| Odesílatel dostane to co poslal | Pošle prázdný token dalšímu počítači a opakuje v dalším kole. |
| Odesílatel a příjemce se vypne  | [[#Síťový monitor]] vyprázdní rámec                           |
| Kdo vygeneruje první token      | [[#Síťový monitor]] se o to postará                           |

## Nedeterministické metody
### Aloha
- @ Počítače prostě pošlou rámec na médium, pokud chtějí komunikovat. 
- Nastávají <font color="#ffff00">kolize, při více odesílatelích</font>
- Odesílatel čeká na potvrzení, že data byla předána
	- Pokud dojde ke kolizi, tak odesílatel nedostane potvrzení. :LiArrowBigRight:
	- Čeká na potvrzení náhodný časový úsek a pak pošle data znovu
### Modified Aloha
- @ Funguje stejně, jako aloha ale poslouchá medium a když někdo vysílá tak nezačne vysílat.
- Méně kolizí než v čisté Aloha
### CSMA/CD
- @ Je to nejčastější přístupová metoda sítě Ethernet. Která kouká do média na data, která posílá a <font color="#ffff00">je schopna říct, jestli došlo při kolizi</font>.
- Carrier Sense Multiple Access Collision Detection
- Nedeterministická
- Pro Ethernetové sítě
- $ Posílá data na médium, pokud nikdo jiný neposílá dat
>Porovnává data na médiu s tím co na médium posílá 
>Pokud se data neshodují, došlo ke kolizi. V tomto případě přestane posílat a počká než bude na mediu volno a začne posílat znovu.
#### Rozšíření
- $ Po kolizi oba počítače čekají náhodnou dobu.
	- Do kabelu začne vysílat nestandartní sekvenci, které se říká JAM
- Při každé následující kolizi se zdvojnásobí maximální čekací čas.
- Po 15 kolizích se vyhodí chyba a přenos skončí.
### CSMA/CA
- @ Přístupová metoda, která se používá speciálně navržena pro Wireless Networks
- Carrier Sense Multiple Access Collision Aviodance
- Snaží se, aby nevznikaly kolize.
- $ Poslouchá jestli je volno(slyší jen blízká zařízení). Když je volno začne vysílat po náhodné době. Pro velká data pošle AP všem, že nemají vysílat, až na toho kdo má tato data