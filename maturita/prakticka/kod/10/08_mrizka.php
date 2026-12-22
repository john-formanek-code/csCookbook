<?php
require_once "db_connect.php";
// příprava pro zkoušku ukázky: dvě obsazená místa, přihlášená je eva (id 2)
$db->exec("INSERT INTO rezervace (id_studovna, misto, uziv_id) VALUES (1, 2, 2), (1, 4, 3)");
$ja = 2;

$obsazeno = [];
foreach($db->query("SELECT id_studovna, misto, uziv_id FROM rezervace") as $r) {
    $obsazeno[$r["id_studovna"]][$r["misto"]] = $r["uziv_id"];
}

foreach($db->query("SELECT * FROM studovna ORDER BY id_studovna")->fetchAll() as $s) {
    echo "<tr>\n  <td>" . htmlspecialchars($s["nazev"]) . "</td>\n";
    for($misto = 1; $misto <= $s["mist"]; $misto++) {
        $kdo = $obsazeno[$s["id_studovna"]][$misto] ?? null;
        if($kdo === null) {
            $text = $ja ? "Rezervovat" : "Volno";
        } else {
            $text = ($kdo == $ja) ? "Zrušit" : "Obsazeno";
        }
        echo "  <td>$text</td>\n";
    }
    echo "</tr>\n";
}
