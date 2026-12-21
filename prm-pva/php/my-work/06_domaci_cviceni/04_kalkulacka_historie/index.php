<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kalkulacka s historii</title>
</head>
<body>
    <h1>Kalkulacka s historii</h1>

    <?php
        if(isset($_GET["reset"])) {
            //smazeme historii
            unset($_SESSION["historie"]);
        }

        //prvni navsteva -> prazdna historie
        if(!isset($_SESSION["historie"])) {
            $_SESSION["historie"] = array();
        }

        //hodnoty do formulare (aby tam zustala posledni zadana cisla)
        $num1 = "";
        $num2 = "";
        $op = "+";

        if(isset($_POST["num1"]) && isset($_POST["num2"]) && isset($_POST["operation"])) {
            $num1 = (float)$_POST["num1"];
            $num2 = (float)$_POST["num2"];
            $op = htmlspecialchars($_POST["operation"]);
            $chyba = ""; //prazdny text = bez chyby

            switch($op) {
                case "+":
                    $vysledek = $num1 + $num2;
                    break;

                case "-":
                    $vysledek = $num1 - $num2;
                    break;

                case "*":
                    $vysledek = $num1 * $num2;
                    break;

                case "/":
                    if($num2 == 0) {
                        $chyba = "Nulou delit nelze!";
                    } else {
                        $vysledek = $num1 / $num2;
                    }
                    break;

                default:
                    $chyba = "Neznama operace!";
                    break;
            }

            if($chyba != "") {
                echo "<p style=\"color: red\">Chyba: " . $chyba . "</p>";
            } else {
                $radek = $num1 . " " . $op . " " . $num2 . " = " . $vysledek;
                echo "<p>Vysledek: <b>" . $radek . "</b></p>";

                //ulozime do historie, drzime max 5 zaznamu
                $_SESSION["historie"][] = $radek;
                if(count($_SESSION["historie"]) > 5) {
                    array_shift($_SESSION["historie"]); //smaze prvni (nejstarsi) prvek
                }
            }
        }
    ?>

    <form method="post" action="index.php">
        <input type="number" step="any" name="num1" placeholder="Zadej cislo" required value="<?php echo $num1; ?>"/>
        <select name="operation">
            <option value="+" <?php echo $op == "+" ? "selected" : ""; ?>>+</option>
            <option value="-" <?php echo $op == "-" ? "selected" : ""; ?>>-</option>
            <option value="*" <?php echo $op == "*" ? "selected" : ""; ?>>*</option>
            <option value="/" <?php echo $op == "/" ? "selected" : ""; ?>>/</option>
        </select>
        <input type="number" step="any" name="num2" placeholder="Zadej cislo" required value="<?php echo $num2; ?>"/>
        <input type="submit" value="Spocitej">
    </form>

    <h3>Historie (poslednich 5, nejnovejsi nahore)</h3>
    <?php
        if(count($_SESSION["historie"]) == 0) {
            echo "<p>Zatim nic.</p>";
        } else {
            echo "<ol>";
            //odzadu -> nejnovejsi nahore
            for($i = count($_SESSION["historie"]) - 1; $i >= 0; $i--) {
                echo "<li>" . $_SESSION["historie"][$i] . "</li>";
            }
            echo "</ol>";
        }
    ?>

    <form method="get" action="">
        <input type="submit" name="reset" value="Smazat historii" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
