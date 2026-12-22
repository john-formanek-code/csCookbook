<?php
$db = new mysqli("localhost", "root", "", "knihovna");
$db->set_charset("utf8mb4");

$id = 1;
$query = $db->prepare("SELECT nazev, cena FROM kniha
                       WHERE id_autor = ? ORDER BY nazev");
$query->bind_param("i", $id);           // i = celé číslo, d = desetinné, s = text
$query->execute();
$result = $query->get_result();

while($row = $result->fetch_assoc()) {
    echo htmlspecialchars($row["nazev"]) . ", " . $row["cena"] . "\n";
}
