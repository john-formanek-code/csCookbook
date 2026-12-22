<?php
function patri($n, $typ) {
    return $typ === "suda" ? $n % 2 == 0 : $n % 2 == 1;
}

$typy = ["suda" => "Sudá čísla", "licha" => "Lichá čísla"];
$vybrane = isset($_POST["typ"]) ? (array)$_POST["typ"] : [];

if (count($vybrane) === 0) {
    echo "<p>Vyber aspoň jeden typ.</p>\n";
}
foreach ($typy as $typ => $popis) {
    if (in_array($typ, $vybrane)) {            // jen zaškrtnuté
        $cisla = [];
        for ($n = 1; $n <= 10; $n++) {
            if (patri($n, $typ)) {
                $cisla[] = $n;
            }
        }
        echo "<p>$popis: " . implode(", ", $cisla) . "</p>\n";
    }
}
?>
