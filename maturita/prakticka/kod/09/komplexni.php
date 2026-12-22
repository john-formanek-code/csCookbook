<?php
function naGoniometricky($re, $im) {
    $abs = sqrt($re * $re + $im * $im);
    $uhel = round(rad2deg(atan2($im, $re)), 3);      // pozor na pořadí: y, x
    return round($abs, 3) . " * (cos($uhel) + i*sin($uhel))";
}

function naAlgebraicky($abs, $uhel) {
    $re = round($abs * cos(deg2rad($uhel)), 3);
    $im = round($abs * sin(deg2rad($uhel)), 3);
    return "$re " . ($im < 0 ? "-" : "+") . " " . abs($im) . " i";
}

echo naGoniometricky(23, 312) . "\n";
echo naAlgebraicky(23, 100) . "\n";
echo round(rad2deg(acos(3 / 5)), 3) . " x " . round(rad2deg(atan2(-4, 3)), 3) . "\n";
?>
