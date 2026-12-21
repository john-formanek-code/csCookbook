<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Seznam ukolu</title>
</head>
<body>
    <h1>Seznam ukolu</h1>

    <?php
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
            $ukol = trim($_POST["ukol"]); //trim smaze mezery na zacatku a na konci

            if($ukol == "") {
                $chyba = "Ukol nesmi byt prazdny!";
            } else {
                $_SESSION["ukoly"][] = htmlspecialchars($ukol); //pridame na konec pole
            }
        }

        //smazani ukolu podle jeho cisla (indexu) v poli
        if(isset($_GET["smazat"])) {
            $i = (int)$_GET["smazat"];

            if(isset($_SESSION["ukoly"][$i])) {
                unset($_SESSION["ukoly"][$i]);
            }
        }
    ?>

    <form method="post" action="index.php">
        <input type="text" name="ukol" placeholder="Novy ukol" required autofocus>
        <input type="submit" value="Pridat">
    </form>

    <?php
        if($chyba != "") {
            echo "<p style=\"color: red\">Chyba: " . $chyba . "</p>";
        }

        echo "<p>Pocet ukolu: " . count($_SESSION["ukoly"]) . "</p>";

        if(count($_SESSION["ukoly"]) == 0) {
            echo "<p>Nic nemas, hura!</p>";
        } else {
            echo "<ol>";
            //$i je index v poli -> posleme ho v odkazu, at vime, co smazat
            foreach($_SESSION["ukoly"] as $i => $ukol) {
                echo "<li>" . $ukol . " <a href=\"index.php?smazat=" . $i . "\">Hotovo</a></li>";
            }
            echo "</ol>";
        }
    ?>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Smazat vse">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
