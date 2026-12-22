<?php
require_once "funkce.php";

$teploty = isset($_POST["teplota"]) ? (array)$_POST["teplota"] : [];
$soucet = 0;
$chyba = count($teploty) === 0;             // bez dat se průměr počítat nesmí

foreach ($teploty as $text) {
    $t = nactiDesetinne($text);
    if ($t === null) {
        $chyba = true;
        break;
    }
    $soucet += $t;
}

if ($chyba) {
    echo "<p>Vyplň všechny teploty čísly.</p>\n";
} else {
    echo "<p>Průměr: " . round($soucet / count($teploty), 2) . "</p>\n";
}
?>
