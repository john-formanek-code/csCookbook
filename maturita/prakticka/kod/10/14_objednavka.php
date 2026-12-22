<?php
require_once "db_connect.php";

function objednej($db, $ja) {
    try {
        $db->beginTransaction();
        $db->prepare("INSERT INTO objednavka (uziv_id) VALUES (?)")->execute([$ja]);
        $idObjednavky = $db->lastInsertId();

        $query = $db->prepare("INSERT INTO polozka
                                   (id_objednavka, id_kniha, pocet, cena)
                               SELECT ?, p.id_kniha, p.pocet, k.cena
                               FROM kosik p JOIN kniha k ON p.id_kniha = k.id_kniha
                               WHERE p.uziv_id = ?");
        $query->execute([$idObjednavky, $ja]);
        if($query->rowCount() == 0) {
            throw new RuntimeException("Košík je prázdný.");
        }
        $db->prepare("DELETE FROM kosik WHERE uziv_id = ?")->execute([$ja]);
        $db->commit();
        return $idObjednavky;
    } catch(Exception $e) {
        $db->rollBack();
        return 0;
    }
}

echo "první pokus:  objednávka " . objednej($db, 2) . "\n";
echo "druhý pokus:  objednávka " . objednej($db, 2) . "\n";
$q = $db->query("SELECT (SELECT COUNT(*) FROM objednavka), (SELECT COUNT(*) FROM polozka)");
echo "v databázi:   " . implode(" objednávka, položek ", $q->fetch(PDO::FETCH_NUM)) . "\n";
