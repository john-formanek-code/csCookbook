<?php
require_once "db_connect.php";

$hledej = trim($_GET["hledej"] ?? "");
$povolene = ["nazev" => "nazev", "cena" => "cena", "nejnovejsi" => "rok DESC"];
$razeni = $povolene[$_GET["razeni"] ?? ""] ?? "nazev";

$query = $db->prepare("SELECT nazev, rok, cena FROM kniha
                       WHERE nazev LIKE ? ORDER BY $razeni");
$query->execute(["%$hledej%"]);
$knihy = $query->fetchAll();

if(count($knihy) == 0) {
    echo "Nenalezen žádný výskyt.\n";
}
foreach($knihy as $k) {
    echo htmlspecialchars($k["nazev"]) . ", " . $k["rok"] . ", " . $k["cena"] . "\n";
}
