<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Caesarova sifra</title>
</head>
<body>
    <h1>Caesarova sifra</h1>

    <?php
        if(isset($_GET["reset"])) {
            unset($_SESSION["historie"]);
        }

        if(!isset($_SESSION["historie"])) {
            $_SESSION["historie"] = array();
        }

        //hodnoty do formulare
        $text = "";
        $posun = 3;
        $smer = "sifrovat";

        if(isset($_POST["text"]) && isset($_POST["posun"]) && isset($_POST["smer"])) {
            $text = strtoupper($_POST["text"]); //vsechno na velka pismena
            $posun = (int)$_POST["posun"];
            $smer = ($_POST["smer"] == "desifrovat" ? "desifrovat" : "sifrovat");

            //desifrovani = posun na druhou stranu
            $kolik = ($smer == "sifrovat" ? $posun : 26 - $posun);

            $vysledek = "";
            for($i = 0; $i < strlen($text); $i++) {
                $znak = $text[$i];

                if($znak >= "A" && $znak <= "Z") {
                    //pismeno -> cislo 0-25, posun, zpet na pismeno
                    $cislo = ord($znak) - ord("A");
                    $cislo = ($cislo + $kolik) % 26;
                    $vysledek = $vysledek . chr($cislo + ord("A"));
                } else {
                    //mezery, cisla, interpunkce zustanou
                    $vysledek = $vysledek . $znak;
                }
            }

            //ulozime do historie (max 5)
            $_SESSION["historie"][] = htmlspecialchars($text) . " -> " . htmlspecialchars($vysledek) . " (" . $smer . ", posun " . $posun . ")";
            if(count($_SESSION["historie"]) > 5) {
                array_shift($_SESSION["historie"]);
            }

            echo "<p>Vysledek: <b>" . htmlspecialchars($vysledek) . "</b></p>";
        }
    ?>

    <form method="post" action="index.php">
        <input type="text" name="text" placeholder="Text" required size="40" value="<?php echo htmlspecialchars($text); ?>"><br>
        Posun: <input type="number" name="posun" min="1" max="25" required value="<?php echo $posun; ?>"><br>
        <input type="radio" name="smer" id="sifrovat" value="sifrovat" <?php echo $smer == "sifrovat" ? "checked" : ""; ?>>
        <label for="sifrovat">Zasifrovat</label>
        <input type="radio" name="smer" id="desifrovat" value="desifrovat" <?php echo $smer == "desifrovat" ? "checked" : ""; ?>>
        <label for="desifrovat">Desifrovat</label><br>
        <input type="submit" value="Provest">
    </form>

    <h3>Historie (poslednich 5)</h3>
    <?php
        for($i = 0; $i < count($_SESSION["historie"]); $i++) {
            echo $_SESSION["historie"][$i] . "<br>";
        }
    ?>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Smazat historii" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
