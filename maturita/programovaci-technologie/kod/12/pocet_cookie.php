<?php
$pocet = isset($_COOKIE["pocet"]) ? (int)$_COOKIE["pocet"] + 1 : 1;
setcookie("pocet", $pocet, time() + 3600);      // musí být před výpisem, platí hodinu
echo "<p>Zobrazeno: $pocet</p>\n";
?>
