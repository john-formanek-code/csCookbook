<?php
    ob_start(); //zapnuti output bufferingu

    if(isset($_GET["reset"])) {
        //smazeme cookies
        setcookie("num1", "", time() - 3600);
        setcookie("num2", "", time() - 3600);
        setcookie("operation", "", time() - 3600);
        setcookie("pocet", "", time() - 3600);
        unset($_COOKIE["num1"]);
        unset($_COOKIE["num2"]);
        unset($_COOKIE["operation"]);
        unset($_COOKIE["pocet"]);
    }

    //posledni priklad z cookies -> predvyplnime formular
    $num1 = isset($_COOKIE["num1"]) ? (float)$_COOKIE["num1"] : "";
    $num2 = isset($_COOKIE["num2"]) ? (float)$_COOKIE["num2"] : "";
    $op = isset($_COOKIE["operation"]) ? htmlspecialchars($_COOKIE["operation"]) : "+";
    $pocet = isset($_COOKIE["pocet"]) ? (int)$_COOKIE["pocet"] : 0;

    $radek = ""; //hotovy priklad "3 + 4 = 7"
    $chyba = ""; //prazdny text = bez chyby

    if(isset($_GET["num1"]) && isset($_GET["num2"]) && isset($_GET["operation"])) {
        $num1 = (float)$_GET["num1"];
        $num2 = (float)$_GET["num2"];
        $op = htmlspecialchars($_GET["operation"]);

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

        //povedlo se -> ulozime priklad do cookies a zvetsime pocet
        if($chyba == "") {
            $radek = $num1 . " " . $op . " " . $num2 . " = " . $vysledek;
            $pocet++;

            setcookie("num1", $num1, time() + 3600);
            setcookie("num2", $num2, time() + 3600);
            setcookie("operation", $op, time() + 3600);
            setcookie("pocet", $pocet, time() + 3600);
        }
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kalkulacka - cookies</title>
</head>
<body>
    <h1>Kalkulacka (pamatuje si posledni priklad)</h1>

    <form action="" method="get">
        <input type="number" step="any" name="num1" placeholder="Zadej cislo" required value="<?php echo $num1; ?>"/>
        <select name="operation">
            <option value="+" <?php echo $op == "+" ? "selected" : ""; ?>>+</option>
            <option value="-" <?php echo $op == "-" ? "selected" : ""; ?>>-</option>
            <option value="*" <?php echo $op == "*" ? "selected" : ""; ?>>*</option>
            <option value="/" <?php echo $op == "/" ? "selected" : ""; ?>>/</option>
        </select>
        <input type="number" step="any" name="num2" placeholder="Zadej cislo" required value="<?php echo $num2; ?>"/>
        <input type="submit" name="submit" value="Send">
    </form>

    <?php
        if($chyba != "") {
            echo "<p style=\"color: red\">Chyba: " . $chyba . "</p>";
        } else if($radek != "") {
            echo "<p>Vysledek: <b>" . $radek . "</b></p>";
        }

        echo "<p>Pocet vypoctu: " . $pocet . "</p>";
    ?>

    <form action="" method="get">
        <input type="submit" name="reset" value="Reset">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
