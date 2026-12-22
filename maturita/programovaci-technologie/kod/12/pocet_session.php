<?php
session_start();                                // musí být před výpisem
if (!isset($_SESSION["pocet"])) {
    $_SESSION["pocet"] = 0;                     // první návštěva
}
$_SESSION["pocet"]++;
echo "<p>Zobrazeno: " . $_SESSION["pocet"] . "</p>\n";
?>
