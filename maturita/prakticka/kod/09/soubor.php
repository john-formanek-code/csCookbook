<?php
$soubor = "vysledky.txt";
file_put_contents($soubor, "Eva;12\n", FILE_APPEND);
file_put_contents($soubor, "Petr;7\n", FILE_APPEND);

if (file_exists($soubor)) {
    $radky = file($soubor, FILE_IGNORE_NEW_LINES | FILE_SKIP_EMPTY_LINES);
    foreach ($radky as $radek) {
        list($jmeno, $body) = explode(";", $radek);
        echo "<tr><td>" . htmlspecialchars($jmeno) . "</td><td>$body</td></tr>\n";
    }
}
?>
