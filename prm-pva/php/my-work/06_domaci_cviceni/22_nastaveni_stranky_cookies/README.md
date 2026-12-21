# 22 Nastavení stránky (cookies + všechny prvky formuláře)

Použité jsou všechny prvky formuláře z cv3 (`index.php`): text, select, radio, checkbox, fieldset a label.
Ukládá se do cookies jako v cv4 a cv5.

## Zadání
Formulář **Nastavení** ve fieldsetu:
- **Jméno** (text): stránka pozdraví „Ahoj, jméno!“, bez jména „Ahoj, návštěvníku!“.
- **Barva pozadí** (select): bílá, žlutá, modrá, zelená.
- **Velikost písma** (radio): malé 12 px, střední 16 px, velké 24 px.
- **Tučné písmo** (checkbox).

Nastavení se po kliknutí na **Uložit** hned projeví na celé stránce a uloží se do **cookies** na 30 dní.
Při dalším otevření stránka vypadá stejně a formulář je předvyplněný. Tlačítko **Výchozí nastavení** cookies smaže.

## Chování
1. První otevření: bílé pozadí, 16 px, normální písmo, „Ahoj, návštěvníku!“
2. Jméno Honza, modrá, velké, tučně a Uložit: modré pozadí, 24 px, tučně, „Ahoj, Honza!“
3. Zavřu a znovu otevřu stránku: pořád modrá, 24 px, tučně. Ve formuláři je Honza, vybraná modrá,
   zaškrtnuté Velké i Tučné.
4. Výchozí nastavení: zpátky bílá, 16 px, návštěvník.

## Jak to funguje
- Na `<body>` je `style` poskládaný z proměnných:
  `background-color: <?php echo $barva; ?>; font-size: <?php echo $velikost; ?>px; ...`
- Pořadí v kódu: **reset → načíst z cookies (nebo výchozí) → přepsat z formuláře a uložit**.
- U každého prvku se aktuální hodnota označí ternárním operátorem: `selected` u selectu a `checked`
  u radia a checkboxu.

## Pozor
- **Nezaškrtnutý checkbox se vůbec neodešle**, proto `isset($_POST["tucne"]) ? 1 : 0`.
- Do cookie se ukládá původní text a `htmlspecialchars` se dělá až při načtení. Jinak by se při každém
  uložení `&` znovu escapovalo (`&amp;amp;`).
