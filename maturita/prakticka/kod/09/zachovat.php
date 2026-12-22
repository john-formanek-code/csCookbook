<?php
$barvy = ["cervena" => "červená", "zelena" => "zelená", "modra" => "modrá"];
$barva = isset($_GET["barva"]) ? $_GET["barva"] : "cervena";
$tucne = isset($_GET["tucne"]);

echo "<select name=\"barva\">\n";
foreach ($barvy as $klic => $popis) {
    $s = $klic === $barva ? " selected" : "";
    echo "<option value=\"$klic\"$s>$popis</option>\n";
}
echo "</select>\n";
$ch = $tucne ? " checked" : "";
echo "<input type=\"checkbox\" name=\"tucne\" value=\"1\"$ch> tučně\n";
?>
