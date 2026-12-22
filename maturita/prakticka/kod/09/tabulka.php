<?php
$radky = 2;
$sloupce = 3;

echo "<table>\n";
for ($i = 1; $i <= $radky; $i++) {
    echo "<tr>";
    for ($j = 1; $j <= $sloupce; $j++) {
        echo "<td>" . $i * $j . "</td>";
    }
    echo "</tr>\n";
}
echo "</table>\n";
?>
