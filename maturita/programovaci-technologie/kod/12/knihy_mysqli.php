<?php
$db = new mysqli("localhost", "root", "", "knihovna");
$db->set_charset("utf8mb4");

$do = 190;
$query = $db->prepare("SELECT nazev, cena FROM kniha WHERE cena <= ? ORDER BY cena");
$query->bind_param("i", $do);                   // i = celé číslo, s = text
$query->execute();
$result = $query->get_result();
while ($row = $result->fetch_assoc()) {
    echo htmlspecialchars($row["nazev"]) . ", " . $row["cena"] . "\n";
}
?>
