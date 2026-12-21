# 02 Ping / Pong / Pang (cookies)

## Zadání
Stejné jako úloha 01, jen data předávejte pomocí **cookies** (platnost 1 hodina).

## Chování
Chová se stejně jako 01:
1. První otevření: nové ID, COUNT = 1, LAST PAGE = unknown.
2. F5: COUNT se nezmění, počet návštěv dané stránky se zvětší.
3. Přechod na jinou stránku: COUNT + 1.
4. Reset smaže cookies v prohlížeči a stránka se načte jako poprvé (nové ID).

Rozdíl proti 01: data jsou uložená v prohlížeči. Dají se prohlédnout i změnit
(F12 → Application/Úložiště → Cookies) a vydrží i po zavření prohlížeče, dokud nevyprší (1 h).

## Porovnej s 01 (session)
| session (01) | cookies (02) |
|---|---|
| `session_start();` | nic, jen `ob_start();` |
| `$_SESSION["count"] = $count;` | `setcookie("count", $count, time() + 3600);` |
| čtení `$_SESSION["count"]` | čtení `$_COOKIE["count"]` |
| reset: `unset($_SESSION["count"]);` | reset: `setcookie("count", "", time() - 3600);` + `unset($_COOKIE["count"]);` |
| nová hodnota je vidět hned | nová hodnota je v `$_COOKIE` až při **dalším** načtení |

## Pozor
- `setcookie()` posílá hlavičku. Proto musí na začátku být `ob_start()`, jinak to po vypsání HTML spadne
  s chybou „headers already sent“.
- `unset($_COOKIE["x"])` sám cookie **nesmaže**, smaže jen proměnnou v PHP. V prohlížeči ji smaže až
  `setcookie("x", "", time() - 3600)`.
- `$_COOKIE[$thisPage] = $visits;` je tam proto, aby se nová hodnota vypsala už teď a ne až při dalším načtení.
