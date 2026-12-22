<?php
// vrátí celé číslo z rozsahu, nebo null, když vstup nevyhovuje
function nactiCele($text, $min, $max) {
    $cislo = filter_var($text, FILTER_VALIDATE_INT);
    if ($cislo === false || $cislo < $min || $cislo > $max) {
        return null;
    }
    return $cislo;
}

// vrátí desetinné číslo (čárka i tečka), nebo null
function nactiDesetinne($text) {
    $text = str_replace(",", ".", trim($text));
    return is_numeric($text) ? (float)$text : null;
}
?>
