<?php
require_once "db_connect.php";

function rezervuj($db, $idStudovna, $misto, $ja) {
    try {
        $query = $db->prepare("INSERT INTO rezervace (id_studovna, misto, uziv_id)
                               VALUES (?, ?, ?)");
        $query->execute([$idStudovna, $misto, $ja]);
        return "rezervováno";
    } catch(PDOException $e) {
        if($e->errorInfo[1] == 1062) {
            return "místo je už obsazené";
        }
        throw $e;
    }
}

function zrus($db, $idStudovna, $misto, $ja) {
    $query = $db->prepare("DELETE FROM rezervace
                           WHERE id_studovna = ? AND misto = ? AND uziv_id = ?");
    $query->execute([$idStudovna, $misto, $ja]);
    return $query->rowCount() == 1 ? "zrušeno" : "to není tvoje rezervace";
}

echo "eva, místo 1:         " . rezervuj($db, 2, 1, 2) . "\n";
echo "petr, místo 1:        " . rezervuj($db, 2, 1, 3) . "\n";
echo "petr ruší místo evy:  " . zrus($db, 2, 1, 3) . "\n";
echo "eva ruší své místo:   " . zrus($db, 2, 1, 2) . "\n";
