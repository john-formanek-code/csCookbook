<?php
require_once "db_connect.php";

$id = (int)($_GET["id"] ?? 0);
$query = $db->prepare("SELECT nazev, rok FROM kniha WHERE id_kniha = ?");
$query->execute([$id]);
$kniha = $query->fetch();

if($kniha === false) {
    echo "Taková kniha neexistuje.";
} else {
    echo htmlspecialchars($kniha["nazev"]) . " (" . $kniha["rok"] . ")";
}
