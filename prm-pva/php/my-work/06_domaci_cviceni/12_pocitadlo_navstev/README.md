# 12 Počítadlo návštěv „Vítej zpět“ (cookies)

## Zadání
Stránka si pamatuje návštěvníka pomocí **cookies** (platnost 30 dní).
- Při první návštěvě: „**Vítej poprvé**, návštěvníku!“
- Při dalších návštěvách: „**Vítej zpět**!“, kolikátá je to návštěva a **datum a čas poslední návštěvy**.
- Uživatel může ve formuláři zadat jméno. Uloží se do cookie a dál se používá v pozdravu.
- Tlačítko **Zapomeň mě** smaže všechny cookies.

## Chování
1. První otevření: „Vítej poprvé, návštěvníku!“
2. F5: „Vítej zpět, návštěvníku! Tohle je tvoje 2. návštěva. Naposledy jsi tu byl: 09.12.2026 14:05:31“
3. Zadám jméno Honza: „Vítej zpět, Honza!“ Uložení jména je taky načtení stránky, takže se počítá jako návštěva.
4. Zavřu prohlížeč a přijdu zítra: stránka si mě pamatuje (počet, jméno, čas poslední návštěvy).
5. Zapomeň mě: cookies se smažou a znovu se ukáže „Vítej poprvé, návštěvníku!“

## Proč cookies (a ne session)
Má to vydržet i **po zavření prohlížeče**, třeba do zítřka. Session končí se zavřením prohlížeče, cookie
s nastavenou platností (`time() + 3600 * 24 * 30`) ne.

## Pozor
- Čas poslední návštěvy: **nejdřív přečíst** starou hodnotu z `$_COOKIE`, **pak** uložit nový čas.
  V obráceném pořadí by se vypisoval aktuální čas.
- `date("d.m.Y H:i:s")` je aktuální datum a čas. `date_default_timezone_set` nastaví české pásmo.
- Hodnoty z cookie se vypisují přes `htmlspecialchars`, protože uživatel může cookie ručně přepsat.
