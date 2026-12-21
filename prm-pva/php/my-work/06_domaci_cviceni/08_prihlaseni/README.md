# 08 Přihlášení (session)

## Zadání
Tři stránky:
- `login.php`: formulář jméno + heslo. Platní uživatelé jsou v asociativním poli (`jméno => heslo`).
  Při úspěšném přihlášení se jméno uloží do **session** a stránka přesměruje na `tajne.php`. Při špatném
  jménu nebo hesle se vypíše chyba a počet špatných pokusů.
- `tajne.php`: přístupná jen přihlášenému uživateli. Nepřihlášeného přesměruje na `login.php`.
  Zobrazí jméno a kolikrát byl uživatel na tajné stránce.
- `logout.php`: odhlásí uživatele (zruší session) a přesměruje na `login.php`.

Uživatelé: `admin` / `admin123`, `pepa` / `heslo`.

## Chování
1. Otevřu `tajne.php` bez přihlášení: přesměruje mě na `login.php`.
2. Zadám `admin` / `spatne`: „Špatné jméno nebo heslo! (špatných pokusů: 1)“, jméno zůstane ve formuláři.
3. Zadám `admin` / `admin123`: přesměruje mě na `tajne.php` s textem „Přihlášen: admin, na tajné stránce jsi
   byl 1x“. Obnovit: 2x, 3x …
4. Otevřu `login.php`, když jsem přihlášený: rovnou mě to pošle na `tajne.php`.
5. Odhlásit: session se zruší, jsem na loginu a `tajne.php` mě zase nepustí.

## Proč session
Kdo je přihlášený, **musí** být uložené v session. Kdyby to bylo v cookie, uživatel by si mohl ručně
vytvořit cookie `uzivatel=admin` a byl by přihlášený bez hesla.

## Pozor
- `header("Location: ...")` je přesměrování. Posílá hlavičku, takže musí být před HTML (nebo musí být zapnutý
  `ob_start()`). Hned za něj patří `exit;`, aby se zbytek stránky už neprováděl.
- Zrušení session: `session_unset()` smaže proměnné, `session_destroy()` zruší celou session.
  Případně stačí `unset($_SESSION["uzivatel"]);`.
- `isset($uzivatele[$jmeno])` ověří, že uživatel existuje, ještě než se porovná heslo.
