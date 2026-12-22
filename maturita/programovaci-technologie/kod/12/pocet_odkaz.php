<?php
$pocet = isset($_GET["pocet"]) ? (int)$_GET["pocet"] + 1 : 1;
echo "<p>Zobrazeno: $pocet</p>\n";
echo "<a href=\"pocet_odkaz.php?pocet=$pocet\">Znovu</a>\n";
?>
