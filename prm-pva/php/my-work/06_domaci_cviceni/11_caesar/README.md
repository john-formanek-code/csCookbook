# 11 Caesarova šifra (session)

Caesarova šifra je jedno z vašich maturitních témat z PRM („Jednoduché šifrovací algoritmy“),
takže se může objevit i v PHP.

## Zadání
Formulář: text, posun (1–25) a radio **Zašifrovat / Dešifrovat**.
- Text převeďte na velká písmena. Písmena A–Z posuňte v abecedě o daný posun, dokola (po Z následuje A).
  Ostatní znaky (mezery, čísla, interpunkce) nechte beze změny.
- Vypište výsledek. Každá operace se uloží do **historie** v **session** (posledních 5).
- Tlačítko **Smazat historii**.

## Chování
1. `AHOJ`, posun 3, zašifrovat → `DKRM`.
2. `XYZ`, posun 3 → `ABC` (přetočí se přes konec abecedy).
3. `DKRM`, posun 3, dešifrovat → `AHOJ`.
4. `ahoj svete!` → `DKRM VYHWH!` (malá písmena se převedou na velká, mezera a `!` zůstanou).
5. Historie ukazuje řádky typu `AHOJ -> DKRM (sifrovat, posun 3)`, max. 5.
6. Smazat historii: historie je prázdná.

## Jak to funguje
- `ord("A")` = 65 (ASCII kód), `chr(65)` = `"A"`.
- Písmeno převedu na číslo 0–25: `ord($znak) - ord("A")`. Pak přičtu posun, vezmu `% 26`
  (přetočení dokola) a převedu zpátky na písmeno: `chr($cislo + ord("A"))`.
- Dešifrování je šifrování s posunem `26 - posun`, proto stačí jeden cyklus.

## Pozor
- Text od uživatele se vypisuje přes `htmlspecialchars`. Kdyby někdo zadal `<script>`, nespustí se.
- Česká písmena s diakritikou (č, ř …) se nezašifrují, zůstanou, jak jsou.
