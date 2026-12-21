# 19 Kámen, nůžky, papír (session)

## Zadání
Hra proti počítači. Tři tlačítka **kámen / nůžky / papír**.
- Počítač si vybere náhodně (`rand`).
- Vypište, co zvolil hráč a co počítač, a jestli hráč vyhrál, prohrál, nebo je remíza.
  Kámen tupí nůžky, nůžky stříhají papír, papír balí kámen.
- Skóre (výhry, prohry, remízy) se pamatuje v **session**. Vypište i počet odehraných kol a úspěšnost v %.
- Tlačítko **Nová hra** vynuluje skóre.

## Chování
1. První otevření: skóre 0 : 0 : 0, úspěšnost „-“.
2. Klik na kámen: třeba „Ty: kámen, počítač: nůžky, Vyhrál jsi!“, výhry 1.
3. Po 6 kolech třeba výhry 1, prohry 3, remízy 2, odehráno 6, úspěšnost 17 %.
4. Ručně poslaná volba `bomba` se ignoruje.
5. Nová hra: skóre 0.

## Jak to funguje
- **Tři tlačítka se stejným `name="volba"`.** Odešle se jen to, na které se kliklo, takže
  `$_POST["volba"]` je rovnou „kamen“, „nuzky“ nebo „papir“.
- Počítač: `$moznosti = array("kamen", "nuzky", "papir"); $pocitac = $moznosti[rand(0, 2)];`
- Výhra jsou přesně 3 kombinace spojené `||`. Když to není remíza ani výhra, je to prohra (`else`).

## Pozor
- Úspěšnost dělí počtem kol, proto ternární operátor: `$celkem == 0 ? "-" : ...`.
