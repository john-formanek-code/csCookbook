<?php
$id = isset($_COOKIE["id"]) ? (int)$_COOKIE["id"] : rand(0, 1000);
$pocet = isset($_COOKIE["pocet"]) ? (int)$_COOKIE["pocet"] + 1 : 1;
setcookie("id", $id, time() + 3600);            // platí hodinu
setcookie("pocet", $pocet, time() + 3600);

echo "<p>ID: $id, počet: $pocet</p>\n";         // vypisuje proměnnou, ne $_COOKIE
echo "<p><a href=\"pong.php\">Pong</a></p>\n";
?>
