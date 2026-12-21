# 01 Ping / Pong / Pang (session)

## Zadání
Vytvořte tři stránky `ping.php`, `pong.php` a `pang.php`.
- Při první návštěvě kterékoli stránky dostane uživatel náhodné **ID** (100–1000), které se dál nemění.
- **COUNT** = počet přechodů mezi stránkami. Zvětší se jen tehdy, když uživatel přišel z **jiné** stránky (F5 se nepočítá).
- **LAST PAGE** = stránka, ze které uživatel přišel (napoprvé `unknown`).
- U každé stránky se zobrazí, kolikrát byla navštívena (zde se počítá i F5).
- Odkazy na zbylé dvě stránky a tlačítko **Reset**, které vše vynuluje.
- Data předávejte pomocí **session**.

## Chování
1. První otevření `ping.php`: vygeneruje se ID, COUNT = 1, LAST PAGE = unknown, Ping: 1x.
2. F5 na pingu: COUNT zůstane 1, Ping: 2x, LAST PAGE = ping.
3. Klik na Pong: COUNT = 2, LAST PAGE = ping, Pong: 1x. ID je pořád stejné.
4. Reset smaže všechny hodnoty v session. Stránka se načte jako při první návštěvě a dostane nové ID.

## Proč session
Stav si pamatuje server. Uživatel ho nevidí a nemůže ho podvrhnout (na rozdíl od cookies).
Proti cv7 přibyla třetí stránka a počet návštěv každé stránky zvlášť (`$_SESSION[$thisPage]`).

## Pozor
- `session_start()` musí být na začátku souboru, ještě před HTML.
- `$_SESSION["lastPage"] = $thisPage;` se nastavuje až **na konci**, jinak by se COUNT nikdy nezvětšil.
- Všechny tři soubory jsou skoro stejné. Liší se jen `$thisPage`, nadpis a odkazy.
