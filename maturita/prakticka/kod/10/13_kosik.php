<?php
require_once "db_connect.php";

function doKosiku($db, $ja, $idKniha, $pocet) {
    $query = $db->prepare("INSERT INTO kosik (uziv_id, id_kniha, pocet) VALUES (?, ?, ?)
                           ON DUPLICATE KEY UPDATE pocet = pocet + VALUES(pocet)");
    $query->execute([$ja, $idKniha, $pocet]);
}

function kosik($db, $ja) {
    $query = $db->prepare("SELECT k.nazev, p.pocet, p.pocet * k.cena AS cena
                           FROM kosik p JOIN kniha k ON p.id_kniha = k.id_kniha
                           WHERE p.uziv_id = ? ORDER BY k.nazev");
    $query->execute([$ja]);
    return $query->fetchAll();
}

doKosiku($db, 2, 3, 1);
doKosiku($db, 2, 2, 2);
doKosiku($db, 2, 3, 4);     // stejná kniha podruhé: jen zvýší počet
$celkem = 0;
foreach(kosik($db, 2) as $p) {
    echo $p["nazev"] . " | " . $p["pocet"] . " | " . $p["cena"] . "\n";
    $celkem += $p["cena"];
}
echo "Celkem | $celkem\n";
