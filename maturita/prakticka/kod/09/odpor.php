<?php
function seriove($odpory) {
    $soucet = 0;
    foreach ($odpory as $r) {
        $soucet += $r;
    }
    return $soucet;
}

function paralelne($odpory) {
    $soucet = 0;
    foreach ($odpory as $r) {
        $soucet += 1 / $r;           // r nesmí být nula
    }
    return 1 / $soucet;
}

$odpory = [10, 10, 10, 5, 5];
echo seriove($odpory) . "\n";
echo paralelne($odpory) . "\n";
echo round(paralelne($odpory), 3) . "\n";
?>
