# PVA 10b – SQL dotazy nad DB Telefonní seznam (fotka papírového zadání)

| | |
|---|---|
| **Rok maturity** | 2016 (repozitář je záloha maturity 2016 autora; fotka papírového zadání z jeho složky `PVA/10b` (přímý údaj o roce na fotce není)) |
| **Předmět** | PVA |
| **Body** | 10b |
| **Typ / ostrost** | Fotka vytištěného zadání (papír s hlavičkou „PVA 10b“); nejpravděpodobněji ostré zadání maturity 2016 autora repozitáře. |
| **Zdrojový repozitář** | https://github.com/Ash258/SSPTAJI (Jakub Čábera, SŠPTA Jihlava, IT, maturita 2016), commit HEAD `6781b36` |
| **Původní URL na školním serveru** | žádná, je to fotka vytištěného papírového zadání |

## Soubory zadání v této složce

- `PRAKTICKÁ/PVA/10b/zadani.jpg`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/zadani.jpg>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)
- `PRAKTICKÁ/PVA/25b/PVA 08_25B TELEFONNI SEZNAM/telefony.sql` → uloženo jako `db_z_reseni_telefony.sql`. SQL dump (phpMyAdmin 3.3.3) ležící v repozitáři u řešení. Data **neodpovídají** screenshotům (testovací záznamy), takže je to spíš databáze ze žákova řešení než učitelův podklad. Struktura tabulek je ale použitelná
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/25b/PVA%2008_25B%20TELEFONNI%20SEZNAM/telefony.sql>  
  (commit [9fc0bbd](https://github.com/Ash258/SSPTAJI/commit/9fc0bbd0519a209d84dcd7d340bc7d8f1aab6256) „Add Hotel, Eshop, Telefonni seznam“)

## Zadání

<!--ZADANI-->
*Přepsáno ze screenshotu (fotky vytištěného zadání)*

**Hlavička listu:** „PVA 10b“

**SQL Dotazy nad DB Telefonní seznam**

> Spolu se zadáním dostanete SQL script DB Telefonní seznam, kterou si můžete importovat do Server2GO a testovat si, zda SQL dotaz, který jste sestavili, vrací požadované výsledky.
>
> Nad DB Telefonní seznam sestavte následující dotazy:
>
> 1. Vypiš jména, města a telefonní čísla všech domácností, které jsou z Prahy.
> 2. Pro každé město spočítej počet domácností, které jsou v něm evidováni.
> 3. Vypiš název, ičo a telefonní číslo všech firem, které jsou z měst, ve kterých nemáme evidovánu žádnou domácnost.
> 4. Vypiš názvy všech měst bez opakování, ve kterých evidujeme nějaké domácnosti, nebo firmy.
> 5. Sestavte aktualizační dotaz, který změní název města na: Jihlava u všech domácností, nebo firem, které jsou z města: Praha.
>
> Tento úkol bude obsažen v samostatné kapitole v dokumentaci. Každý dotaz označte číslem, poté uveďte samotný SQL dotaz a poté stručně popište Vaše řešení.

Pod listem prosvítá další list s textem „…maturitní zkoušky … Programovací technologie … – A“ (nečitelné). Šlo zřejmě o titulní list s variantou A.

**Databáze** (podle `db_z_reseni_telefony.sql`, což je DB stejné úlohy jako 25b Telefonní seznam):
- `telefony_domacnosti` (`telefony_domacnosti_id`, `telefony_domacnosti_jmeno`, `telefony_domacnosti_mesto`, `telefony_domacnosti_telefon`)
- `telefony_firmy` (`telefony_firmy_id`, `telefony_firmy_nazev`, `telefony_firmy_ico`, `telefony_firmy_mesto`, `telefony_firmy_telefon`)
- `uziv` (`uziv_id`, `uziv_login`, `uziv_heslo`), kterou 10b úloha nepotřebuje

**Požadavky (shrnutí):** 5 dotazů: SELECT s WHERE, GROUP BY s COUNT, NOT IN s poddotazem, UNION/DISTINCT a UPDATE nad dvěma tabulkami. Každý dotaz se zapíše do dokumentace s číslem, SQL a popisem.

Pozor: autorovo řešení `Q_2.sql` používá `COUNT(*) … GROUP BY` a `Q_5.sql` dva samostatné UPDATE. Je to jen jeden žák, správnost nikdo neověřil.
<!--/ZADANI-->

## Řešení

- `PRAKTICKÁ/PVA/10b/Q_1.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/Q_1.sql>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)
- `PRAKTICKÁ/PVA/10b/Q_2.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/Q_2.sql>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)
- `PRAKTICKÁ/PVA/10b/Q_3.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/Q_3.sql>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)
- `PRAKTICKÁ/PVA/10b/Q_4.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/Q_4.sql>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)
- `PRAKTICKÁ/PVA/10b/Q_4_2.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/Q_4_2.sql>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)
- `PRAKTICKÁ/PVA/10b/Q_5.sql`
  <https://github.com/Ash258/SSPTAJI/blob/6781b36817df1aee0f7d961eb8fc88384a8e341a/FINAL_PDF/PRAKTICK%C3%81/PVA/10b/Q_5.sql>  
  (commit [131c1b6](https://github.com/Ash258/SSPTAJI/commit/131c1b6efe29753e714dea5974f0cb1082bb3779) „Add 10 points PVA“)

Lokální kopie řešení je v podsložce `reseni/` (soubory jen ke čtení, nic se nespouštělo).
Část souborů už dřív stáhl jiný agent do `z-internetu/stazene/PVA/Ash258-SSPTAJI/sql_10b/` (obsah ověřen jako shodný s gitovými bloby).
