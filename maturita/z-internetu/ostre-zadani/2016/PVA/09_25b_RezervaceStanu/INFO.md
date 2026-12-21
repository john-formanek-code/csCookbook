# PVA 25b – Rezervace stanů (PVA_25_09_Stany)

| | |
|---|---|
| **Rok maturity** | 2016 (cesta `maturita2016/` v adresním řádku screenshotů (ověřeno např. u `PVA_25_01_Eshop/eshop_index.php`)) |
| **Předmět** | PVA |
| **Body** | 25b |
| **Typ / ostrost** | Zadání z učitelova referenčního webu na školním serveru (`http://192.168.221.4/maturita2016/…`); screenshoty pořídil autor repozitáře (maturita 2016), některé s jeho červenými poznámkami. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | není vidět (oříznutý screenshot) |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/Zadání/PVA_12_25B Rezervace Stanu/Zadání/Screenshot_1.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_12_25B%20Rezervace%20Stanu/Zad%C3%A1n%C3%AD/Screenshot_1.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_12_25B Rezervace Stanu/Zadání/Screenshot_2.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_12_25B%20Rezervace%20Stanu/Zad%C3%A1n%C3%AD/Screenshot_2.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_12_25B Rezervace Stanu/Zadání/Screenshot_3.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_12_25B%20Rezervace%20Stanu/Zad%C3%A1n%C3%AD/Screenshot_3.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_12_25B Rezervace Stanu/Zadání/Screenshot_4.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_12_25B%20Rezervace%20Stanu/Zad%C3%A1n%C3%AD/Screenshot_4.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_12_25B Rezervace Stanu/Zadání/Screenshot_6.png`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_12_25B%20Rezervace%20Stanu/Zad%C3%A1n%C3%AD/Screenshot_6.png>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)
- `PRAKTICKÁ/PVA/Zadání/PVA_12_25B Rezervace Stanu/Zadání/stany.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/Zad%C3%A1n%C3%AD/PVA_12_25B%20Rezervace%20Stanu/Zad%C3%A1n%C3%AD/stany.sql>  
  (commit [8d9a5d4](https://github.com/Ash258/SSPTAJI/commit/8d9a5d48f6093a3020c069378ba5315835370d17) „Add PVA asignment“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu*

**Název aplikace:** „Rezervace stanu“. Je to stejná aplikace se stejnými výchozími daty jako v roce 2015 (`2015/PVA/09_25b_RezervaceStanu`, kde je vidět adresa `…/maturita2015/PVA_25_09_Stany/stany_index.php`).

Screenshoty jsou oříznuté. Na Screenshot_3 je nahoře jen spodní okraj lišty prohlížeče a adresa čitelná není. Číslování je 1, 2, 3, 4, 6 (Screenshot_5 chybí). Červené poznámky: žádné.

**Hlavní stránka, nepřihlášený (Screenshot_6, výchozí stav)**
- Nadpis „Rezervace stanu“, vpravo „login:“, „heslo:“ a tlačítko „Prihlasit“.
- Každý výlet: nadpis, „Vlastnik stanu: <login>“ a řádek buněk s místy (login rezervujícího nebo „volno“):
  - Vylet 1, vlastník uziv1: uziv2 | volno
  - Vylet 2, vlastník uziv1: uziv2 | volno | volno
  - Vylet 3, vlastník uziv2: uziv1

**Hlavní stránka, přihlášený uziv1 (Screenshot_1)**
- Vpravo „Prihlasen: uziv1“, tlačítko „Odhlasit“ a odkaz „Novy stan“.
- Pod Vylet 3, kde má uziv1 rezervované místo, je odkaz „Zrusit rezervaci“.
- U Vylet 1 a 2, jejichž vlastníkem je uziv1, zůstávají volná místa jako prostý text „volno“ bez odkazu.
- Jak se rezervuje volné místo v cizím stanu, na screenshotech vidět není (nejisté).

**Nový stan (Screenshot_2)**
- Nadpis „Novy stan“, rámeček (fieldset) „Vypsani noveho stanu“.
- Pole „Nazev vyletu:“ (vyplněno „blabla“), rozbalovací seznam „Pocet volnych mist:“ (vybráno 2; rozsah hodnot není vidět) a tlačítko „Pridej stan“.

**Po přidání (Screenshot_3, přihlášený)**
- Na konci seznamu přibyl výlet „blabla“, „Vlastnik stanu: uziv1“, místa volno | volno.

**Po odhlášení (Screenshot_4)**
- Nepřihlášený pohled včetně nového výletu „blabla“. Odkaz „Zrusit rezervaci“ zmizel.

**Rozdíl oproti 2015:** 2015 má jen výchozí nepřihlášenou stránku (shodnou se Screenshot_6). 2016 navíc ukazuje přihlášený stav, formulář „Novy stan“ a odkaz „Zrusit rezervaci“. Registrace ani hlášky přihlášení nejsou vidět.

### Databáze

Ze `stany.sql` (DB `stany`, utf8_czech_ci, dump ze soboty 21. 2. 2015; data odpovídají screenshotům, nejspíš učitelův podklad):
- `stany_stany` (`stany_stany_id`, `stany_stany_nazevVyletu`, `stany_stany_pocetMist`, `stany_stany_vlastnikId`): (1, Vylet 1, 2 místa, vlastník 1), (2, Vylet 2, 3, 1), (3, Vylet 3, 1, 2)
- `stany_rezervace` (`stany_rezervace_id`, `stany_rezervace_stanId`, `stany_rezervace_uzivatelId`): stan 3 → uziv1, stan 1 → uziv2, stan 2 → uziv2
- `uziv` (`uziv_id`, `uziv_login` UNIQUE, `uziv_heslo` jako MD5): uziv1–uziv3, heslo je MD5 loginu

### Požadavky (shrnutí)

- Výpis výletů s vlastníkem stanu a buňkami míst (login nebo „volno“; počet buněk = `pocetMist`).
- Přihlášení a odhlášení (MD5, session); po přihlášení „Prihlasen: <login>“, „Odhlasit“, odkaz „Novy stan“.
- Formulář „Novy stan“ (název výletu, počet volných míst ze seznamu). Nový stan dostane jako vlastníka přihlášeného uživatele.
- „Zrusit rezervaci“ u výletů, kde má přihlášený rezervaci.
- Rezervace volného místa v cizím stanu (nejisté, na screenshotech není).
<!--/ZADANI-->

## Řešení

_V repozitáři žádné řešení k této úloze není._
