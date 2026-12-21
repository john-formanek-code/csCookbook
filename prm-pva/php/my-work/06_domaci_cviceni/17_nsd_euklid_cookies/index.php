<?php
    ob_start(); //zapnuti output bufferingu

    if(isset($_GET["reset"])) {
        //smazeme cookies
        setcookie("a", "", time() - 3600);
        setcookie("b", "", time() - 3600);
        unset($_COOKIE["a"]);
        unset($_COOKIE["b"]);
    }

    //posledni zadane hodnoty z cookies (aby byly predvyplnene ve formulari)
    $a = isset($_COOKIE["a"]) ? (int)$_COOKIE["a"] : "";
    $b = isset($_COOKIE["b"]) ? (int)$_COOKIE["b"] : "";

    //odeslany formular -> nove hodnoty + ulozit do cookies
    if(isset($_POST["a"]) && isset($_POST["b"])) {
        $a = (int)$_POST["a"];
        $b = (int)$_POST["b"];

        setcookie("a", $a, time() + 3600);
        setcookie("b", $b, time() + 3600);
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>NSD a NSN</title>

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
    <h1>NSD a NSN (Eukliduv algoritmus)</h1>

    <form method="POST" action="index.php">
        <input type="number" name="a" min="1" required placeholder="Cislo a" value="<?php echo $a; ?>">
        <input type="number" name="b" min="1" required placeholder="Cislo b" value="<?php echo $b; ?>">
        <input type="submit" value="Spocitat">
    </form>

    <form method="GET" action="index.php">
        <input type="submit" name="reset" value="RESET">
    </form>

    <?php
        if(isset($_POST["a"])) {
            if($a < 1 || $b < 1) {
                echo "<p>Spatny vstup (obe cisla musi byt vetsi nez 0).</p>";
            } else {
                $x = $a;
                $y = $b;

                echo "<table>";
                echo "<tr><th>Delenec</th><th>Delitel</th><th>Podil</th><th>Zbytek</th></tr>";

                //delime, dokud zbytek neni 0
                while($y != 0) {
                    $podil = (int)($x / $y);
                    $zbytek = $x % $y;

                    echo "<tr><td>" . $x . "</td><td>" . $y . "</td><td>" . $podil . "</td><td>" . $zbytek . "</td></tr>";

                    //z delitele je novy delenec, ze zbytku novy delitel
                    $x = $y;
                    $y = $zbytek;
                }
                echo "</table>";

                $nsd = $x; //posledni nenulovy zbytek
                $nsn = (int)($a / $nsd) * $b;

                echo "<p>NSD(" . $a . ", " . $b . ") = <b>" . $nsd . "</b></p>";
                echo "<p>NSN(" . $a . ", " . $b . ") = <b>" . $nsn . "</b></p>";
                echo "<p>" . ($nsd == 1 ? "Cisla jsou nesoudelna." : "Cisla jsou soudelna.") . "</p>";
            }
        }
    ?>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
