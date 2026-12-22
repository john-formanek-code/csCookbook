<?php
$dph = 21;

function cenaSDph($cena, $sazba) {
    return $cena * (1 + $sazba / 100);
}

function spatne($cena) {
    return $cena * (1 + $dph / 100);     // $dph tady neexistuje
}

echo cenaSDph(200, $dph) . "\n";
echo @spatne(200) . "\n";
?>
