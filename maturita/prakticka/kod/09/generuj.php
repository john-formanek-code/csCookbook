<?php
require_once "funkce.php";

$pocet = isset($_POST["pocet"]) ? nactiCele($_POST["pocet"], 1, 1000) : null;
if ($pocet === null) {
    echo "<p>Zadej počet dnů, aspoň 1.</p>\n";
} else {
    $pocet = min($pocet, 5);                       // nejvýš 5 polí
    echo "<form action=\"vysledek.php\" method=\"post\">\n";
    for ($i = 1; $i <= $pocet; $i++) {
        $cislo = sprintf("%03d", $i);              // 001, 002, ...
        echo "Den: $cislo <input type=\"text\" name=\"teplota[]\"><br>\n";
    }
    echo "<input type=\"submit\" value=\"Počítej\">\n</form>\n";
}
?>
