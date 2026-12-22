<?php
require_once "db_connect.php";

$query = $db->prepare("SELECT s.nazev, s.mist - COUNT(r.misto) AS volno
                       FROM studovna s
                       LEFT JOIN rezervace r ON r.id_studovna = s.id_studovna
                       GROUP BY s.id_studovna, s.nazev, s.mist");
$query->execute();
foreach($query as $s) {
    echo htmlspecialchars($s["nazev"]) . ": volno " . $s["volno"] . "\n";
}
