<?php
    ob_start(); //zapnuti output bufferingu
    date_default_timezone_set("Europe/Prague"); //aby sedel cas

    $platnost = time() + 3600 * 24 * 30; //cookies plati 30 dni

    if(isset($_GET["reset"])) {
        //zapomen me - smazeme vsechny cookies
        setcookie("pocet", "", time() - 3600);
        setcookie("posledni", "", time() - 3600);
        setcookie("jmeno", "", time() - 3600);
        unset($_COOKIE["pocet"]);
        unset($_COOKIE["posledni"]);
        unset($_COOKIE["jmeno"]);
    }

    //pocet navstev
    if(isset($_COOKIE["pocet"])) {
        $pocet = (int)$_COOKIE["pocet"] + 1;
    } else {
        $pocet = 1;
    }
    setcookie("pocet", $pocet, $platnost);

    //cas posledni navstevy - nejdriv precteme stary, pak ulozime novy
    if(isset($_COOKIE["posledni"])) {
        $posledni = htmlspecialchars($_COOKIE["posledni"]);
    } else {
        $posledni = "";
    }
    setcookie("posledni", date("d.m.Y H:i:s"), $platnost);

    //jmeno - z formulare, jinak z cookie
    if(isset($_POST["jmeno"])) {
        $jmeno = htmlspecialchars($_POST["jmeno"]);
        setcookie("jmeno", $_POST["jmeno"], $platnost);
    } else if(isset($_COOKIE["jmeno"])) {
        $jmeno = htmlspecialchars($_COOKIE["jmeno"]);
    } else {
        $jmeno = "";
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pocitadlo navstev</title>
</head>
<body>
    <?php
        $osloveni = ($jmeno == "" ? "navstevniku" : $jmeno);

        if($pocet == 1) {
            echo "<h1>Vitej poprve, " . $osloveni . "!</h1>";
        } else {
            echo "<h1>Vitej zpet, " . $osloveni . "!</h1>";
            echo "<p>Tohle je tvoje " . $pocet . ". navsteva.</p>";
            echo "<p>Naposledy jsi tu byl: " . $posledni . "</p>";
        }
    ?>

    <form method="post" action="index.php">
        <input type="text" name="jmeno" placeholder="Tvoje jmeno" required value="<?php echo $jmeno; ?>">
        <input type="submit" value="Ulozit jmeno">
    </form>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Zapomen me" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
