<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bankomat</title>
</head>
<body>
    <h1>Bankomat</h1>

    <?php
        if(isset($_GET["reset"])) {
            unset($_SESSION["zustatek"]);
            unset($_SESSION["historie"]);
        }

        //prvni navsteva -> na uctu je 1000 Kc
        if(!isset($_SESSION["zustatek"])) {
            $_SESSION["zustatek"] = 1000;
            $_SESSION["historie"] = array();
        }

        $chyba = ""; //prazdny text = bez chyby

        if(isset($_POST["castka"]) && isset($_POST["akce"])) {
            $castka = (int)$_POST["castka"];

            if($castka <= 0) {
                $chyba = "Castka musi byt vetsi nez 0!";
            } else if($_POST["akce"] == "Vlozit") {
                $_SESSION["zustatek"] += $castka;
                $_SESSION["historie"][] = "+" . $castka . " Kc";
            } else if($_POST["akce"] == "Vybrat") {
                if($castka % 100 != 0) {
                    $chyba = "Bankomat vydava jen po 100 Kc!";
                } else if($castka > $_SESSION["zustatek"]) {
                    $chyba = "Nedostatek penez na uctu!";
                } else {
                    $_SESSION["zustatek"] -= $castka;
                    $_SESSION["historie"][] = "-" . $castka . " Kc";
                }
            }

            //drzime jen poslednich 5 pohybu
            if(count($_SESSION["historie"]) > 5) {
                array_shift($_SESSION["historie"]); //smaze prvni (nejstarsi) prvek
            }
        }

        if($chyba != "") {
            echo "<p style=\"color: red\">Chyba: " . $chyba . "</p>";
        }

        echo "<h2>Zustatek: " . $_SESSION["zustatek"] . " Kc</h2>";
    ?>

    <!-- dve tlacitka se stejnym name -> v $_POST["akce"] je to, na ktere se kliklo -->
    <form method="post" action="index.php">
        <input type="number" name="castka" min="1" required placeholder="Castka v Kc">
        <input type="submit" name="akce" value="Vlozit">
        <input type="submit" name="akce" value="Vybrat">
    </form>

    <h3>Poslednich 5 pohybu (nejnovejsi nahore)</h3>
    <?php
        if(count($_SESSION["historie"]) == 0) {
            echo "<p>Zatim zadne pohyby.</p>";
        } else {
            //odzadu -> nejnovejsi nahore
            for($i = count($_SESSION["historie"]) - 1; $i >= 0; $i--) {
                echo $_SESSION["historie"][$i] . "<br>";
            }
        }
    ?>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Reset (zpet na 1000 Kc)">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
