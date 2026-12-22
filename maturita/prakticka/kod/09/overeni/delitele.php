<?php
function soucetDelitelu($n) {
    $soucet = 0;
    for ($i = 1; $i <= $n / 2; $i++) {    // větší vlastní dělitel než n/2 není
        if ($n % $i == 0) {
            $soucet += $i;
        }
    }
    return $soucet;
}

echo soucetDelitelu(6) . "\n";            // 1 + 2 + 3
echo soucetDelitelu(12) . "\n";           // 1 + 2 + 3 + 4 + 6
echo soucetDelitelu(25) . "\n";           // 1 + 5
?>
