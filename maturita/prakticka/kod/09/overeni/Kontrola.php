<?php
// přepočet čísel, která se v kapitole uvádějí
require_once "delitele.php";
$typ = ["abundantni" => [], "perfektni" => [], "deficientni" => []];
for ($n = 2; $n <= 25; $n++) {
    $s = soucetDelitelu($n);
    $typ[$s > $n ? "abundantni" : ($s == $n ? "perfektni" : "deficientni")][] = $n;
}
foreach ($typ as $k => $v) echo "$k: " . implode(", ", $v) . "\n";
echo "box: ", 200 + 2 * 10 + 2 * 2, " ", 200 - 2 * 10 - 2 * 2, " ", 224 + 2 * 5, "\n";
echo "prumer: ", (1 * 2 + 3 * 1 + 2 * 5) / (2 + 1 + 5), "\n";
echo "teplota: ", round(36.6 * 1.8 + 32, 1), " ", round(-40 * 1.8 + 32, 1), "\n";
echo "castka 288: "; $c = 288; foreach ([200, 100, 50, 20, 10, 5, 2, 1] as $b) { if ($c >= $b) echo intdiv($c, $b), "x$b "; $c %= $b; } echo "\n";
echo "dalsi delitel: ", soucetDelitelu(1), " ", soucetDelitelu(28), "\n";
?>
