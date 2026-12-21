<?php
    ob_start(); //zapnuti output bufferingu

    $platnost = time() + 3600 * 24 * 30; //cookies plati 30 dni

    if(isset($_GET["reset"])) {
        //vychozi nastaveni - smazeme cookies
        setcookie("jmeno", "", time() - 3600);
        setcookie("barva", "", time() - 3600);
        setcookie("velikost", "", time() - 3600);
        setcookie("tucne", "", time() - 3600);
        unset($_COOKIE["jmeno"]);
        unset($_COOKIE["barva"]);
        unset($_COOKIE["velikost"]);
        unset($_COOKIE["tucne"]);
    }

    //nastaveni z cookies, jinak vychozi hodnoty
    $jmeno = isset($_COOKIE["jmeno"]) ? htmlspecialchars($_COOKIE["jmeno"]) : "";
    $barva = isset($_COOKIE["barva"]) ? htmlspecialchars($_COOKIE["barva"]) : "white";
    $velikost = isset($_COOKIE["velikost"]) ? (int)$_COOKIE["velikost"] : 16;
    $tucne = isset($_COOKIE["tucne"]) ? (int)$_COOKIE["tucne"] : 0;

    //odeslany formular -> nove nastaveni + ulozit do cookies
    if(isset($_POST["jmeno"]) && isset($_POST["barva"]) && isset($_POST["velikost"])) {
        $jmeno = htmlspecialchars($_POST["jmeno"]);
        $barva = htmlspecialchars($_POST["barva"]);
        $velikost = (int)$_POST["velikost"];
        $tucne = isset($_POST["tucne"]) ? 1 : 0; //nezaskrtnuty checkbox se vubec neposle

        //do cookie jde puvodni text, htmlspecialchars se dela az pri nacteni
        setcookie("jmeno", $_POST["jmeno"], $platnost);
        setcookie("barva", $_POST["barva"], $platnost);
        setcookie("velikost", $velikost, $platnost);
        setcookie("tucne", $tucne, $platnost);
    }

    $pozdrav = ($jmeno == "" ? "Ahoj, navstevniku!" : "Ahoj, " . $jmeno . "!");
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nastaveni stranky</title>
</head>
<body style="background-color: <?php echo $barva; ?>; font-size: <?php echo $velikost; ?>px; font-weight: <?php echo $tucne == 1 ? "bold" : "normal"; ?>;">
    <h1><?php echo $pozdrav; ?></h1>
    <p>Tahle stranka si pamatuje tvoje nastaveni 30 dni (v cookies).</p>

    <form method="post" action="index.php">
        <fieldset>
            <legend>Nastaveni</legend>

            Jmeno: <input type="text" name="jmeno" maxlength="20" value="<?php echo $jmeno; ?>"><br>

            Barva pozadi:
            <select name="barva">
                <option value="white" <?php echo $barva == "white" ? "selected" : ""; ?>>Bila</option>
                <option value="lightyellow" <?php echo $barva == "lightyellow" ? "selected" : ""; ?>>Zluta</option>
                <option value="lightblue" <?php echo $barva == "lightblue" ? "selected" : ""; ?>>Modra</option>
                <option value="lightgreen" <?php echo $barva == "lightgreen" ? "selected" : ""; ?>>Zelena</option>
            </select><br>

            Velikost pisma:
            <input type="radio" name="velikost" id="v12" value="12" <?php echo $velikost == 12 ? "checked" : ""; ?>><label for="v12">Male</label>
            <input type="radio" name="velikost" id="v16" value="16" <?php echo $velikost == 16 ? "checked" : ""; ?>><label for="v16">Stredni</label>
            <input type="radio" name="velikost" id="v24" value="24" <?php echo $velikost == 24 ? "checked" : ""; ?>><label for="v24">Velke</label><br>

            <input type="checkbox" name="tucne" id="tucne" value="1" <?php echo $tucne == 1 ? "checked" : ""; ?>><label for="tucne">Tucne pismo</label><br>

            <input type="submit" value="Ulozit">
        </fieldset>
    </form>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Vychozi nastaveni">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
