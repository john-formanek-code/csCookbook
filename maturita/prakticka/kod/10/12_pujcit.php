<?php
require_once "db_connect.php";

function pujc($db, $idKniha, $idCtenar) {
    try {
        $db->beginTransaction();
        $query = $db->prepare("UPDATE kniha SET kusu = kusu - 1
                               WHERE id_kniha = ? AND kusu > 0");
        $query->execute([$idKniha]);
        if($query->rowCount() == 0) {
            $db->rollBack();
            return "kniha není k dispozici";
        }
        $query = $db->prepare("INSERT INTO vypujcka (id_kniha, id_ctenar, pujceno)
                               VALUES (?, ?, CURDATE())");
        $query->execute([$idKniha, $idCtenar]);
        $db->commit();
        return "půjčeno";
    } catch(PDOException $e) {
        $db->rollBack();
        return "nepovedlo se, nic se nezměnilo";
    }
}

$kusu = fn($id) => $db->query("SELECT kusu FROM kniha WHERE id_kniha = $id")->fetchColumn();
echo "čtenář 2, kniha 5:   " . pujc($db, 5, 2) . ", kusů: " . $kusu(5) . "\n";
echo "čtenář 3, kniha 5:   " . pujc($db, 5, 3) . ", kusů: " . $kusu(5) . "\n";
echo "čtenář 999, kniha 4: " . pujc($db, 4, 999) . ", kusů: " . $kusu(4) . "\n";
