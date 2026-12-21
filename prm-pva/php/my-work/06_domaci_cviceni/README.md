# Domácí cvičení PHP: 25 úloh na cookies a session

Všechno je napsané stejnou syntaxí jako cvičení (`zajic/...`): `ob_start()` nahoře, `if(isset(...))`,
`echo "..." . $x . "<br>";`, reset přes `?reset`, komentáře bez diakritiky. Žádné vlastní knihovny,
každá úloha je samostatná složka. Všechny jsou otestované.

Spuštění: ve složce `06_domaci_cviceni` spusť `php -S localhost:8000` a otevři třeba
`http://localhost:8000/01_ping_pong_pang_session/ping.php`.

---

## Co kdy používat

| chci | použij | jak |
|---|---|---|
| poslat hodnotu na **další stránku** kliknutím | **GET v odkazu** | `<a href="pong.php?id=5&cnt=2">`, čte se `$_GET["id"]` |
| odeslat **formulář**: krátká data, nevadí, že jsou vidět v URL (kalkulačka, tlačítko Reset) | **form GET** | `<form method="get">`, čte se `$_GET[...]` |
| odeslat **formulář**: hesla, delší text, něco, co mění stav | **form POST** | `<form method="post">`, čte se `$_POST[...]` |
| pamatovat si něco **i po zavření prohlížeče** (jméno, nastavení, rekord, poslední vstup) | **cookie** | `setcookie("x", $x, time() + 3600);`, čte se `$_COOKIE["x"]` |
| pamatovat si **stav aplikace** (kdo je přihlášený, košík, tajné číslo, historie, počítadla) | **session** | `$_SESSION["x"] = $x;`, čte se `$_SESSION["x"]` |

### Jak se rozhodnout (v tomhle pořadí)
1. **Píše zadání „pomocí cookies“ nebo „pomocí session“?** Pak použij to. To je nejčastější případ.
2. **Mohl by uživatel podvádět, kdyby to viděl nebo změnil?** (tajné číslo, přihlášení, cena v košíku) → **session**.
   Cookie si uživatel přečte i přepíše přes F12.
3. **Má to vydržet do zítřka nebo i po zavření prohlížeče?** → **cookie** s platností. Session zmizí se zavřením prohlížeče.
4. **Je to pole?** (historie, košík, statistika) → **session**. Cookie umí jen text.
5. **Stačí to předat jen o jednu stránku dál?** → **GET v odkazu**.

### Rozdíl cookie a session v kódu
| | session | cookie |
|---|---|---|
| začátek souboru | `ob_start(); session_start();` | `ob_start();` |
| uložit | `$_SESSION["x"] = $x;` | `setcookie("x", $x, time() + 3600);` |
| přečíst | `$_SESSION["x"]` | `$_COOKIE["x"]` |
| smazat | `unset($_SESSION["x"]);` | `setcookie("x", "", time() - 3600);` + `unset($_COOKIE["x"]);` |
| kde jsou data | na serveru | v prohlížeči uživatele |
| nová hodnota vidět | hned | v `$_COOKIE` až při **dalším** načtení stránky |
| vydrží | do zavření prohlížeče | do konce platnosti (i přes zavření prohlížeče) |
| umí pole | ano | ne, jen text |

---

## Kostra, podle které jsou napsané všechny úlohy

```php
<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session (u cookies tenhle radek neni)
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Uloha</title>
</head>
<body>
    <?php
        //1) RESET
        if(isset($_GET["reset"])) {
            unset($_SESSION["pocet"]);
        }

        //2) NACIST (prvni navsteva -> vychozi hodnota)
        if(isset($_SESSION["pocet"])) {
            $pocet = $_SESSION["pocet"];
        } else {
            $pocet = 0;
        }

        //3) ZPRACOVAT FORMULAR
        if(isset($_POST["cislo"])) {
            $pocet = $pocet + (int)$_POST["cislo"];
        }

        //4) ULOZIT
        $_SESSION["pocet"] = $pocet;

        //5) VYPSAT
        echo "<p>Pocet: " . $pocet . "</p>";
    ?>

    <form method="post" action="index.php">
        <input type="number" name="cislo" required>
        <input type="submit" value="Odeslat">
    </form>

    <form method="get" action="">
        <input type="submit" name="reset" value="Reset" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
```

---

## Přehled úloh

| složka | úloha | ukládá do | co nového je tam k vidění |
|---|---|---|---|
| `01_ping_pong_pang_session` | ping/pong/pang, ID, count jen při změně stránky, návštěvy každé stránky | session | 3 stránky, `$_SESSION[$thisPage]` |
| `02_ping_pong_pang_cookies` | totéž jako 01 | cookies | srovnání cookie vs. session, správné mazání cookie |
| `03_hadani_cisla` | hádání čísla 1–100, větší/menší, pokusy, rekord | session + cookie | obojí v jedné úloze a proč |
| `04_kalkulacka_historie` | kalkulačka + posledních 5 výpočtů | session | pole v session, `array_shift`, `selected` |
| `05_semafor` | tlačítko Další přepíná světla | session | stavový automat 0→1→2→3→0, `switch` |
| `06_rgb_led_michani` | R/G/B checkboxy, smíchaná barva | cookies | nezaškrtnutý checkbox se neposílá, `checked` |
| `07_prevod_soustav` | převod do soustavy 2–16 postupným dělením | cookies | tabulka postupu, `$cislice[$zbytek]`, `while` |
| `08_prihlaseni` | login / tajná stránka / logout | session | `header("Location: ...")`, `session_destroy()` |
| `09_kosik` | nabídka zboží, přidat/odebrat, celkem | session | asociativní pole, `foreach`, data v odkazu |
| `10_tabulka_nasobilka` | násobilka, zvýraznění dělitelných, nastavení | cookies | vnořené `for`, výchozí hodnoty |
| `11_caesar` | Caesarova šifra + historie | session | `ord`, `chr`, `% 26` |
| `12_pocitadlo_navstev` | „Vítej poprvé / Vítej zpět, naposledy jsi tu byl…“ | cookies | `date()`, cookie na 30 dní |
| `13_kostka_statistika` | hody kostkou, statistika, průměr, graf | session | pole s indexy 1–6, procenta |
| `14_postupne_deleni_session` | cv6 postupné dělení + historie posledních 5 | session | cv6 přepsané z cookies na session |
| `15_ping_pong_odkaz` | ping/pong/pang jen přes odkaz, jako cv3 | GET v odkazu | data v adrese, srovnání odkaz × cookie × session |
| `16_rgb_led_session` | cv5 s radio tlačítky + kolikrát byla která barva | session | asociativní pole počtů, opravená chyba z cv5 |
| `17_nsd_euklid_cookies` | NSD a NSN s tabulkou postupu | cookies | stejná stavba jako cv6, `while` se zbytkem |
| `18_kalkulacka_cookies` | kalkulačka z cv3, pamatuje si poslední příklad a počet výpočtů | cookies | předvyplnění selectu z cookie |
| `19_kamen_nuzky_papir` | hra proti počítači, skóre, úspěšnost | session | 3 tlačítka se stejným `name` |
| `20_bankomat` | vklad/výběr, po 100 Kč, posledních 5 pohybů | session | víc kontrol za sebou, `%` |
| `21_registrace_3_kroky` | formulář přes 3 stránky + shrnutí | session | předání dat mezi stránkami, přesměrování |
| `22_nastaveni_stranky_cookies` | jméno, barva, velikost a tučné písmo pro celou stránku | cookies | text, select, radio i checkbox naráz |
| `23_seznam_ukolu` | todo list, přidat, smazat podle indexu | session | `foreach` s indexem, `unset` v poli |
| `24_pocitadlo_session_vs_cookie` | jedno počítadlo uložené do session i do cookie | obojí | rozdíl po zavření prohlížeče |
| `25_todo_session` | todo list: hotovo, vrátit, smazat hotové | session | pole v poli (`$ukol["text"]`, `$ukol["hotovo"]`) |

Nejvíc navazují na cvičení ve škole:
- **ping-pong (cv3, cv4, cv7):** 01 session, 02 cookies, 15 odkaz, 21 víc stránek
- **RGB LED (cv5):** 06 checkboxy + cookies, 16 radio + session
- **postupné dělení (cv6):** 14 session, 07 a 17 stejná stavba s jiným algoritmem
- **kalkulačka (cv3):** 04 session, 18 cookies
- **formulářové prvky (cv3):** 22 (všechny naráz)
- **rozcvička na rozdíl cookie a session:** 24

---

## Školní materiály k tématu

- Na GitHubu jsou maturitní podklady ze **SŠPTA Jihlava** (2012–2016, repozitář `Ash258/SSPTAJI`).
  Jsou v nich školní prezentace „PHP – předávání link“, „PHP – cookies“ a „PHP – sessions“ (Ing. Karel Johanovský, 2013).
- **Ping-pong je školní standard.** Ve všech třech prezentacích je stejná aplikace: „dvě stránky, při prvním navštívení
  náhodné ID a počet = 1, při každém přepnutí se počet zvýší“. Nejdřív přes link, pak přes cookies a pak
  přes session. Stejně jste to měli i vy (cv3, cv4, cv7), takže je to úloha, kterou je dobré umět ve všech třech variantách.
- Maturitní otázka 25 „PHP – Cookies a sessions“: `ob_start()` na začátku, `ob_end_flush()` na konci,
  `session_start()`, mazání session přes `unset`, `session_unset()`, `session_destroy()` nebo `$_SESSION = array()`.
- Školní prezentace uvádí tři způsoby, jak zrušit cookie: prázdnou hodnotu, záporný čas expirace a `unset($_COOKIE[...])`.
  **V prohlížeči ji ale opravdu smaže jen záporný čas** (`setcookie("x", "", time() - 3600)`). `unset` smaže jen proměnnou v PHP.

---

## Chytáky
- `setcookie()`, `session_start()` a `header()` posílají hlavičku, takže musí být **před HTML**, nebo musí být nahoře `ob_start()`.
- Cookie nastavená teď je v `$_COOKIE` až **při dalším načtení**. Vypisuj hodnotu z proměnné, ne z `$_COOKIE`
  (v cv5 je přesně tahle chyba, barva tam zaostává o jedno kliknutí).
- Nezaškrtnutý **checkbox se vůbec neposílá**, proto se testuje přes `isset($_GET["r"])`.
- Před čtením z `$_GET`, `$_POST`, `$_COOKIE` nebo `$_SESSION` vždycky `isset`. Jinak PHP při první návštěvě hlásí warning.
- **POST** formulář na stránce, která má tlačítko Reset přes GET, má mít `action="index.php"`, ne `action=""`.
  Jinak se `?reset` z adresy pošle znovu a reset se provede při každém dalším odeslání.
  U **GET** formuláře to nevadí, protože prohlížeč adresu za `?` nahradí hodnotami z formuláře.
- `htmlspecialchars()` u všeho, co napsal uživatel a vypisuje se zpátky do stránky (ochrana proti XSS).
