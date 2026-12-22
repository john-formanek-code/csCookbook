<?php
require_once "funkce.php";

$vstup = "";                                   // výchozí hodnoty pro první otevření
$chyba = "";
$vysledek = null;

if (isset($_POST["celsius"])) {                // přišla data z formuláře?
    $vstup = $_POST["celsius"];
    $c = nactiDesetinne($vstup);
    if ($c === null) {
        $chyba = "Zadej teplotu jako číslo.";
    } elseif ($c < -273.15) {
        $chyba = "Teplota nemůže být pod absolutní nulou.";
    } else {
        $vysledek = $c * 1.8 + 32;
    }
}
?>
<!DOCTYPE html>
<html lang="cs">
<head>
    <meta charset="UTF-8">
    <title>Převod teploty</title>
</head>
<body>
    <h1>Převod teploty</h1>
    <form action="" method="post">
        <label for="celsius">Stupně Celsia:</label>
        <input type="text" id="celsius" name="celsius"
               value="<?php echo htmlspecialchars($vstup); ?>">
        <input type="submit" value="Převést">
    </form>
    <?php
    if ($chyba !== "") {
        echo "<p>Chyba: $chyba</p>\n";
    } elseif ($vysledek !== null) {
        echo "<p>Výsledek: " . round($vysledek, 1) . " °F</p>\n";
    }
    ?>
</body>
</html>
