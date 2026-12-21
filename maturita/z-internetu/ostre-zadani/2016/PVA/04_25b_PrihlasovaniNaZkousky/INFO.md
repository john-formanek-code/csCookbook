# PVA 25b – Přihlašování na zkoušky (PVA_25_04_…)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | není vidět (oříznutý screenshot) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA 07_25B DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_1.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2007_25B%20DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_1.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 07_25B DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_2.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2007_25B%20DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_2.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 07_25B DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_3.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2007_25B%20DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_3.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA 07_25B DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_5.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA%2007_25B%20DB_PRIHLASOVANY_NA_ZKOUSKY/Screenshot_5.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

Screenshoty jsou oříznuté jen na obsah stránky, adresní řádek na nich není. V číslování chybí `Screenshot_4.png`. Červené poznámky na nich nejsou.

**Název aplikace:** „Prihlasovani na zkousky“ (nadpis H1)

**Rozvržení:** nahoře záhlaví s nadpisem, vlevo tabulka zkoušek, vpravo panel s přihlášením.

**1. Nepřihlášený uživatel** (`Screenshot_3.png`): tabulka `Predmet | Zkousejici | Volna mista | (akce)`, vpravo formulář `login:`, `heslo:` a tlačítko „Prihlasit“.

| Predmet | Zkousejici | Volna mista | |
|---|---|---|---|
| Predmet 1 | Zkousejici 1 | 8 | musite se prihlasit |
| Predmet 2 | Zkousejici 1 | 0 | obsazeno |
| Predmet 3 | Zkousejici 2 | 4 | musite se prihlasit |
| Predmet 4 | Zkousejici 3 | 19 | musite se prihlasit |

**2. Přihlášený uživatel** (`Screenshot_5.png`, `Screenshot_1.png`): v pravém panelu „Prihlasen: uziv1“, tlačítko „Odhlasit“ a odkaz „Moje zkousky“. V posledním sloupci je odkaz „Prihlasit“ (uživatel na zkoušku přihlášen není) nebo „Odhlasit“ (přihlášen je).
- `Screenshot_5`: Predmet 1 – 9 – Prihlasit; Predmet 2 – 0 – Odhlasit; Predmet 3 – 5 – Prihlasit; Predmet 4 – 19 – Odhlasit
- `Screenshot_1` (po přihlášení na Predmet 1 a 3): Predmet 1 – 8 – Odhlasit; Predmet 2 – 0 – Odhlasit; Predmet 3 – 4 – Odhlasit; Predmet 4 – 19 – Odhlasit
- Přihlášení na zkoušku tedy sníží „Volna mista“ o 1 (9→8, 5→4). Že je odhlášení zase zvýší, je nejisté. Co vidí přihlášený u plné zkoušky, na kterou přihlášen není, vidět není (nejspíš „obsazeno“, nejisté).

**3. Moje zkousky** (`Screenshot_2.png`): nadpis „Moje zkousky“, text „Uzivatel: uziv1 a jeho zkousky“, tabulka `Predmet | Zkousejici | Volna mista | (akce)` se zkouškami uživatele (Predmet 1–4, volná místa 8, 0, 4, 19), u každé odkaz „Zrusit“. Pod tabulkou odkaz „Zpet na hlavni stranku“.

**Přihlášení/registrace:** přihlašuje se loginem a heslem, potom se zobrazí „Prihlasen: *login*“ a tlačítko „Odhlasit“. Registrace ani chybová hlášení na screenshotech nejsou.

**Skripty:** adresní řádek není vidět. Ve verzi 2015 byl hlavní skript `PVA_25_04_Zkousky/zkousky_index.php`, pro 2016 nejspíš také (nejisté).

**Rozdíl oproti 2015:** vzhled a texty úvodní stránky pro nepřihlášeného jsou stejné, liší se jen data (Predmet 3 měl v roce 2015 5 volných míst, teď 4). Verze 2015 má jen screenshot nepřihlášeného uživatele.

**Databáze** (odvozeno, SQL podklad u úlohy není):
- `uziv` (id, login, heslo) (odvozeno; ostatní 25b úlohy téhož učitele mají `uziv_id`, `uziv_login`, `uziv_heslo`, tady nejisté)
- zkoušky (id, předmět, zkoušející, počet volných míst) (odvozeno)
- přihlášky (id, id uživatele, id zkoušky) (odvozeno)

**Požadavky (shrnutí):**
- úvodní stránka s tabulkou zkoušek a počtem volných míst
- přihlášení a odhlášení uživatele (session), zobrazení „Prihlasen: *login*“
- nepřihlášený vidí „musite se prihlasit“ nebo „obsazeno“
- přihlášený se na zkoušku přihlásí („Prihlasit“, volná místa −1) a odhlásí z ní („Odhlasit“)
- stránka „Moje zkousky“ se zkouškami přihlášeného uživatele, odkazem „Zrusit“ a návratem na hlavní stránku
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
