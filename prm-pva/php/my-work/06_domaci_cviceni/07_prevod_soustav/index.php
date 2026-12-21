<?php
    ob_start(); //zapnuti output bufferingu

    if(isset($_GET["reset"])) {
        //smazeme cookies
        setcookie("cislo", "", time() - 3600);
        setcookie("zaklad", "", time() - 3600);
        unset($_COOKIE["cislo"]);
        unset($_COOKIE["zaklad"]);
    }

    //posledni zadane hodnoty z cookies (aby byly predvyplnene ve formulari)
    $cislo = isset($_COOKIE["cislo"]) ? (int)$_COOKIE["cislo"] : "";
    $zaklad = isset($_COOKIE["zaklad"]) ? (int)$_COOKIE["zaklad"] : 2;

    //odeslany formular -> prepiseme hodnoty a ulozime do cookies
    if(isset($_POST["cislo"]) && isset($_POST["zaklad"])) {
        $cislo = (int)$_POST["cislo"];
        $zaklad = (int)$_POST["zaklad"];

        setcookie("cislo", $cislo, time() + 3600);
        setcookie("zaklad", $zaklad, time() + 3600);
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Prevod soustav</title>

    <style>
        table, td, th {
            border: 1px solid black;
            border-collapse: collapse;
            padding: 4px;
            text-align: center;
        }
    </style>
</head>
<body>
    <h1>Prevod z desitkove soustavy postupnym delenim</h1>

    <form method="POST" action="index.php">
        <input type="number" name="cislo" min="0" required placeholder="Cislo" value="<?php echo $cislo; ?>">
        <input type="number" name="zaklad" min="2" max="16" required placeholder="Zaklad 2-16" value="<?php echo $zaklad; ?>">
        <input type="submit" value="Prevest">
    </form>

    <form method="GET" action="index.php">
        <input type="submit" name="reset" value="RESET">
    </form>

    <?php
        if(isset($_POST["cislo"])) {
            if($cislo < 0 || $zaklad < 2 || $zaklad > 16) {
                echo "<p>Spatny vstup (cislo >= 0, zaklad 2 az 16).</p>";
            } else {
                $cislice = "0123456789ABCDEF"; //cislice[zbytek] -> znak
                $vysledek = "";
                $n = $cislo;

                echo "<table>";
                echo "<tr><th>Deleni</th><th>Podil</th><th>Zbytek</th></tr>";

                //postupne delime zakladem, dokud nedostaneme 0
                while($n > 0) {
                    $podil = (int)($n / $zaklad);
                    $zbytek = $n % $zaklad;

                    echo "<tr><td>" . $n . " / " . $zaklad . "</td><td>" . $podil . "</td><td>" . $cislice[$zbytek] . "</td></tr>";

                    //zbytky se ctou odspodu -> novy zbytek dame na zacatek
                    $vysledek = $cislice[$zbytek] . $vysledek;
                    $n = $podil;
                }
                echo "</table>";

                //cislo 0 se nedeli, vysledek je rovnou 0
                if($vysledek == "") {
                    $vysledek = "0";
                }

                echo "<p>" . $cislo . " (10) = <b>" . $vysledek . "</b> (" . $zaklad . ")</p>";
            }
        }
    ?>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
