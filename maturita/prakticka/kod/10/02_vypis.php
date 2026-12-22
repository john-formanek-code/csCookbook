<?php
require_once "db_connect.php";

$query = $db->prepare("SELECT k.nazev, k.cena, a.prijmeni
                       FROM kniha k LEFT JOIN autor a ON k.id_autor = a.id_autor
                       ORDER BY k.nazev");
$query->execute();

echo "<table>\n";
echo "<tr><th>Název</th><th>Autor</th><th>Cena</th></tr>\n";
while($row = $query->fetch()) {
    $nazev = htmlspecialchars($row["nazev"]);
    $autor = htmlspecialchars($row["prijmeni"] ?? "neznámý");
    echo "<tr><td>$nazev</td><td>$autor</td><td>" . $row["cena"] . "</td></tr>\n";
}
echo "</table>\n";
