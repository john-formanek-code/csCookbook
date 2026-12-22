<?php
$cena = 20;
$zbozi = ["nazev" => "rohlík"];
echo "Cena: $cena\n";
echo 'Cena: $cena\n';
echo "\n";
echo "Zboží: " . $zbozi["nazev"] . ", dva kusy: " . $cena * 2 . "\n";
echo "Zboží: {$zbozi["nazev"]}\n";
?>
