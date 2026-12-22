<?php
$_GET = ["jmeno" => "", "vek" => "0", "mesto" => "Jihlava"];

foreach (["jmeno", "vek", "mesto", "psc"] as $pole) {
    echo str_pad($pole, 7);
    echo isset($_GET[$pole]) ? "isset " : "----- ";
    echo empty($_GET[$pole]) ? "empty\n" : "-----\n";
}
?>
