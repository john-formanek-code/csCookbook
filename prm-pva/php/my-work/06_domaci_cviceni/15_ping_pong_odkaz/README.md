# 15 Ping / Pong / Pang přes odkaz (GET)

Navazuje na cv3 (`cv3_form__ping_link`). Tam to bylo se dvěma stránkami, tady jsou tři a přibyla LAST PAGE.

## Zadání
Vytvořte tři stránky `ping.php`, `pong.php` a `pang.php`. **Nepoužívejte cookies ani session**, všechna
data se předávají jen **v odkazu** (GET).
- Při první návštěvě se vygeneruje náhodné **ID** (100–1000), které se dál předává v odkazu.
- **COUNT** = počet přechodů mezi stránkami (první stránka = 1).
- **LAST PAGE** = stránka, ze které uživatel přišel (napoprvé `unknown`).
- Na každé stránce jsou odkazy na zbylé dvě stránky a tlačítko **Reset**.

## Chování
1. Otevřu `ping.php`: ID 314, COUNT 1, LAST PAGE unknown.
   Odkaz na Pong vypadá takhle: `pong.php?id=314&cnt=1&last=ping`.
2. Kliknu na Pong: ID 314, COUNT 2, LAST PAGE ping.
3. Kliknu na Pang: COUNT 3, LAST PAGE pong.
4. F5: **nic se nezmění**, protože adresa je pořád stejná.
5. Reset: `pang.php?reset=Reset` nemá v adrese `id`, takže se stránka chová jako při první návštěvě (nové ID, COUNT 1).

## Proč odkaz (a srovnání)
| odkaz (15) | cookies (02) | session (01) |
|---|---|---|
| data jsou vidět v adrese a dají se ručně přepsat | data jsou v prohlížeči (F12) | data jsou na serveru |
| F5 nic nezmění (stejná adresa) | F5 je nové načtení | F5 je nové načtení |
| zavřu stránku a data jsou pryč | vydrží do vypršení | vydrží do zavření prohlížeče |
| nepotřebuje `ob_start()` ani `session_start()` | `ob_start()` | `ob_start()` + `session_start()` |

## Pozor
- Data se musí poslat **v každém** odkazu. Kdo v odkazu zapomene `id`, ztratí ho.
- Odkaz se skládá z řetězců: `"pong.php?id=" . $id . "&cnt=" . $cnt . "&last=" . $thisPage`.
- Reset nepotřebuje žádný kód. Stačí, že v adrese nic není (jako v cv3).
- `(int)` a `htmlspecialchars`: v adrese může uživatel napsat cokoliv, třeba `last=<script>`.
