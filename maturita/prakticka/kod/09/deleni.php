<?php
function vydel($m, $n, $mist) {
    $vysledek = intdiv($m, $n) . ",";
    $zbytek = $m % $n;
    for ($i = 0; $i < $mist; $i++) {
        $m = $zbytek * 10;                 // připsaná nula, jako na papíře
        $vysledek .= intdiv($m, $n);       // další číslice
        $zbytek = $m % $n;
    }
    return $vysledek;
}

echo vydel(22, 7, 5) . "\n";
echo vydel(1, 7, 12) . "\n";
?>
