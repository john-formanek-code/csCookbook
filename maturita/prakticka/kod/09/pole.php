<?php
$znamky = [1, 3, 2];
$znamky[] = 5;                       // přidá na konec, klíč 3
unset($znamky[1]);                   // odebere prvek, klíče zůstanou
echo count($znamky) . " prvky\n";
foreach ($znamky as $klic => $hodnota) {
    echo "$klic => $hodnota\n";
}
$znamky = array_values($znamky);     // přečísluje klíče od nuly
echo implode(", ", $znamky) . "\n";

$student = ["jmeno" => "Eva", "trida" => "4.A"];
$student["vek"] = 18;
foreach ($student as $klic => $hodnota) {
    echo "$klic: $hodnota\n";
}
?>
