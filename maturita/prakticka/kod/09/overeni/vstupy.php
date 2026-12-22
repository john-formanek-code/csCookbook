<?php
require_once "funkce.php";

$testy = ["12", " 12 ", "12abc", "", "3.5", "3,5", "-4", "1e3", "007", "0"];
foreach ($testy as $t) {
    echo str_pad("[$t]", 9);
    echo str_pad(is_numeric($t) ? "ano" : "ne", 5);
    echo str_pad((int)$t, 6);
    echo str_pad(var_export(nactiCele($t, 0, 100), true), 6);
    echo var_export(nactiDesetinne($t), true) . "\n";
}
?>
