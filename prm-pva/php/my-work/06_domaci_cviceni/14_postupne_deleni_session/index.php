<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    if(isset($_GET["reset"])) {
        //smazeme historii
        unset($_SESSION["historie"]);
    }

    //prvni navsteva -> prazdna historie
    if(!isset($_SESSION["historie"])) {
        $_SESSION["historie"] = array();
    }

    //hodnoty do formulare (aby tam zustala posledni zadana cisla)
    $M = "";
    $N = "";
    $COUNT = "";
    $vysledek = "";
    $chyba = "";

    if(isset($_POST["number1"]) && isset($_POST["number2"]) && isset($_POST["number3"])) {
        $M = (int)$_POST["number1"];
        $N = (int)$_POST["number2"];
        $COUNT = (int)$_POST["number3"];

        if($N <= 0 || $M < 0 || $COUNT < 0) {
            $chyba = "M a pocet mist musi byt 0 nebo vic, N musi byt vetsi nez 0!";
        } else {
            //cela cast - stejne jako v cv6
            $result = (int)($M / $N);
            $reminder = $M % $N;
            $cislo = $reminder * 10;

            //carka jen kdyz chceme nejaka desetinna mista
            $vysledek = $result . ($COUNT > 0 ? "," : "");

            //desetinna mista - zbytek * 10 a znovu delime
            for($i = 0; $i < $COUNT; $i++) {
                $result = (int)($cislo / $N);
                $reminder = $cislo % $N;
                $cislo = $reminder * 10;

                $vysledek = $vysledek . $result;

                //po kazdych 10 cislicich mezera (v cv6 tam byl <br>)
                if((($i + 1) % 10) == 0) {
                    $vysledek = $vysledek . " ";
                }
            }

            //ulozime do historie, drzime max 5 zaznamu
            $_SESSION["historie"][] = $M . " / " . $N . " = " . $vysledek;
            if(count($_SESSION["historie"]) > 5) {
                array_shift($_SESSION["historie"]); //smaze prvni (nejstarsi) prvek
            }
        }
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Postupne deleni</title>
</head>
<body>
    <h1>Postupne deleni (session)</h1>

    <form method="POST" action="index.php">
        <input type="number" name="number1" min="0" required placeholder="Cislo M" value="<?php echo $M; ?>">
        <input type="number" name="number2" min="1" required placeholder="Cislo N" value="<?php echo $N; ?>">
        <input type="number" name="number3" min="0" max="1000" required placeholder="Pocet des. mist" value="<?php echo $COUNT; ?>">
        <br>
        <input type="submit" value="Vypocitat">
    </form>

    <form method="GET" action="index.php">
        <input type="submit" name="reset" value="RESET">
    </form>

    <?php
        if($chyba != "") {
            echo "<p style=\"color: red\">Chyba: " . $chyba . "</p>";
        } else if($vysledek != "") {
            echo "<p>Vysledek: <b>" . $M . " / " . $N . " = " . $vysledek . "</b></p>";
        }

        echo "<h3>Historie (poslednich 5, nejnovejsi nahore)</h3>";

        if(count($_SESSION["historie"]) == 0) {
            echo "<p>Zatim nic.</p>";
        } else {
            //odzadu -> nejnovejsi nahore
            for($i = count($_SESSION["historie"]) - 1; $i >= 0; $i--) {
                echo $_SESSION["historie"][$i] . "<br>";
            }
        }
    ?>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
