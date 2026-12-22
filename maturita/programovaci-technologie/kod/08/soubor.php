<?php
$f = fopen("navstevy.txt", "a");        // a = připisuj, w by obsah smazalo
fwrite($f, "Petr;5\n");
fwrite($f, "Jana;8\n");
fclose($f);

$f = fopen("navstevy.txt", "r");
while (($radek = fgets($f)) !== false) {    // false = konec souboru
    $casti = explode(";", trim($radek));
    echo $casti[0], " má ", $casti[1], "\n";
}
fclose($f);
