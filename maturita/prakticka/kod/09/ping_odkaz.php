<?php
$id = isset($_GET["id"]) ? (int)$_GET["id"] : rand(0, 1000);
$pocet = isset($_GET["pocet"]) ? (int)$_GET["pocet"] + 1 : 1;

echo "<p>ID: $id, počet: $pocet</p>\n";
echo "<p><a href=\"pong.php?id=$id&amp;pocet=$pocet\">Pong</a></p>\n";
?>
