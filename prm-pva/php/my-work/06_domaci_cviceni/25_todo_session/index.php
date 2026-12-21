<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    //smazat vse
    if(isset($_GET["reset"])) {
        unset($_SESSION["ukoly"]);
    }

    //prvni navsteva -> prazdny seznam
    if(!isset($_SESSION["ukoly"])) {
        $_SESSION["ukoly"] = array();
    }

    $chyba = ""; //prazdny text = bez chyby

    //pridani ukolu
    if(isset($_POST["ukol"])) {
        $text = trim($_POST["ukol"]); //trim smaze mezery na zacatku a na konci

        if($text == "") {
            $chyba = "Ukol nesmi byt prazdny!";
        } else {
            //kazdy ukol je pole: text + jestli je hotovy
            $_SESSION["ukoly"][] = array("text" => htmlspecialchars($text), "hotovo" => false);
        }
    }

    //oznacit jako hotovy
    if(isset($_GET["hotovo"])) {
        $i = (int)$_GET["hotovo"];

        if(isset($_SESSION["ukoly"][$i])) {
            $_SESSION["ukoly"][$i]["hotovo"] = true;
        }
    }

    //vratit zpet mezi nehotove
    if(isset($_GET["vratit"])) {
        $i = (int)$_GET["vratit"];

        if(isset($_SESSION["ukoly"][$i])) {
            $_SESSION["ukoly"][$i]["hotovo"] = false;
        }
    }

    //smazat jeden ukol
    if(isset($_GET["smazat"])) {
        $i = (int)$_GET["smazat"];

        if(isset($_SESSION["ukoly"][$i])) {
            unset($_SESSION["ukoly"][$i]);
        }
    }

    //smazat vsechny hotove
    if(isset($_GET["smazatHotove"])) {
        foreach($_SESSION["ukoly"] as $i => $ukol) {
            if($ukol["hotovo"]) {
                unset($_SESSION["ukoly"][$i]);
            }
        }
    }

    //spocitame hotove
    $pocetCelkem = count($_SESSION["ukoly"]);
    $pocetHotovych = 0;

    foreach($_SESSION["ukoly"] as $ukol) {
        if($ukol["hotovo"]) {
            $pocetHotovych++;
        }
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Todo list</title>
</head>
<body>
    <h1>Todo list</h1>

    <form method="post" action="index.php">
        <input type="text" name="ukol" placeholder="Novy ukol" required autofocus>
        <input type="submit" value="Pridat">
    </form>

    <?php
        if($chyba != "") {
            echo "<p style=\"color: red\">Chyba: " . $chyba . "</p>";
        }

        echo "<p>Hotovo: " . $pocetHotovych . " z " . $pocetCelkem . "</p>";

        if($pocetCelkem == 0) {
            echo "<p>Nic nemas, hura!</p>";
        } else {
            echo "<ol>";
            //$i je index v poli -> posleme ho v odkazu
            foreach($_SESSION["ukoly"] as $i => $ukol) {
                if($ukol["hotovo"]) {
                    echo "<li><s>" . $ukol["text"] . "</s> <a href=\"index.php?vratit=" . $i . "\">Vratit</a> | <a href=\"index.php?smazat=" . $i . "\">Smazat</a></li>";
                } else {
                    echo "<li>" . $ukol["text"] . " <a href=\"index.php?hotovo=" . $i . "\">Hotovo</a> | <a href=\"index.php?smazat=" . $i . "\">Smazat</a></li>";
                }
            }
            echo "</ol>";
        }
    ?>

    <form method="get" action="index.php">
        <input type="submit" name="smazatHotove" value="Smazat hotove">
        <input type="submit" name="reset" value="Smazat vse">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
