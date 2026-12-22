<?php
require_once "db.php";                                          // 1. připojení

$do = (int)($_GET["do"] ?? 1000);
$query = $db->prepare("SELECT nazev, cena FROM kniha
                       WHERE cena <= ? ORDER BY cena");         // 2. příprava dotazu
$query->execute([$do]);                                         // 3. hodnoty a spuštění

echo "<table>\n";
while ($row = $query->fetch(PDO::FETCH_ASSOC)) {                // 4. čtení po řádcích
    echo "<tr><td>" . htmlspecialchars($row["nazev"])           // 5. výpis do HTML
       . "</td><td>" . $row["cena"] . "</td></tr>\n";
}
echo "</table>\n";
?>
