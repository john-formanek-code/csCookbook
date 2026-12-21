# 13 Házení kostkou se statistikou (session)

## Zadání
Simulace hodu kostkou (`rand(1, 6)`). Ve formuláři se zadává počet hodů (1–1000).
- Zobrazte poslední hod, celkový počet hodů a průměrnou hodnotu.
- Tabulka: pro každé číslo 1–6 kolikrát padlo, kolik je to procent a jednoduchý graf (pruh).
- Statistika se sčítá napříč odesláními. Ukládejte ji do **session**.
- Tlačítko **Reset** vynuluje statistiku.

## Chování
1. První otevření: všechno je 0, poslední hod je „-“, průměr je „-“.
2. Hodit 1×: třeba poslední hod 4, celkem 1, u čtyřky 1× = 100 %.
3. Hodit 1000×: celkem 1001, každé číslo kolem 16,7 %, průměr kolem 3,5. Pruhy jsou zhruba stejně dlouhé.
4. Reset: statistika je zase nulová.

## Jak to funguje
- Statistika je pole v session s indexy 1–6: `$_SESSION["statistika"][$hod]++`.
  Číslo, které padlo, je rovnou index do pole.
- Průměr = součet (číslo × kolikrát) / celkový počet hodů.
- Ternární operátor hlídá dělení nulou: `($celkem == 0 ? "-" : round($soucet / $celkem, 2))`.
- Pruh grafu je `<div>` s šířkou `procent * 3` pixelů.
