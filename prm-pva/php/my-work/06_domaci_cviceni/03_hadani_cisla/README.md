# 03 Hádání čísla (session + cookie)

## Zadání
Počítač si myslí náhodné číslo od 1 do 100. Uživatel zadává tipy do formuláře.
- Po každém tipu stránka napíše **„Moje číslo je VĚTŠÍ / MENŠÍ“**, nebo **„Uhodl jsi“** a počet pokusů.
- Zobrazuje se počet pokusů a seznam všech tipů.
- Po uhodnutí si počítač myslí nové číslo.
- **Nejlepší výsledek** (nejméně pokusů) si stránka pamatuje i po zavření prohlížeče.
- Tlačítko **Nová hra** začne hru znovu.
- Tajné číslo uložte do **session**, nejlepší výsledek do **cookie**.

## Chování
1. První otevření: v session se vytvoří `cislo` (rand 1–100), `pokusy = 0` a prázdné pole `tipy`.
2. Tip 50: „Moje číslo je VĚTŠÍ“, počet pokusů 1, tipy: 50.
3. Tip 75: „MENŠÍ“, počet pokusů 2, tipy: 50 75 …
4. Správný tip: „Uhodl jsi! Číslo bylo X, počet pokusů N“. Když je N menší než dosavadní rekord (nebo rekord
   ještě není), uloží se do cookie `nejlepsi` na 30 dní a vypíše se „Nový rekord!“.
   `cislo` se smaže ze session, takže další tip už patří k nové hře (pokusy i tipy se vynulují).
5. Nová hra: smaže `cislo`, vygeneruje se nové a pokusy i tipy se vynulují. Rekord v cookie zůstane.

## Proč session a proč cookie
- **Tajné číslo → session.** Kdyby bylo v cookie, uživatel by se do ní podíval (F12) a hned by ho věděl.
- **Rekord → cookie.** Má vydržet i po zavření prohlížeče, a session končí se zavřením prohlížeče.

## Pozor
- `$_SESSION["tipy"][] = $tip;` přidá prvek na konec pole. Do session jde uložit i celé pole, do cookie ne
  (cookie umí jen text).
- Podmínka `$nejlepsi == 0 || ...` řeší situaci, kdy ještě žádný rekord neexistuje.
