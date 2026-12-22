<?php
$jmeno  = trim($_POST["jmeno"] ?? "");
$dny    = $_POST["dny"] ?? "";
$zprava = isset($_POST["zprava"]);              // nezaškrtnuté políčko nepřijde

$chyby = [];
if ($jmeno === "") {
    $chyby[] = "Vyplň jméno.";
}
if (!ctype_digit($dny) || $dny < 1 || $dny > 30) {
    $chyby[] = "Počet dnů musí být 1 až 30.";
}

if ($chyby) {
    foreach ($chyby as $chyba) {
        echo "<p>$chyba</p>\n";
    }
} else {
    echo "<p>Rezervace pro " . htmlspecialchars($jmeno) . " na $dny dnů.</p>\n";
    echo "<p>Upozornění: " . ($zprava ? "ano" : "ne") . "</p>\n";
}
?>
