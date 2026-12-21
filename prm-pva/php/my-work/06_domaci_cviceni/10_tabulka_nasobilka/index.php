<?php
    ob_start(); //zapnuti output bufferingu

    if(isset($_GET["reset"])) {
        //smazeme nastaveni
        setcookie("radky", "", time() - 3600);
        setcookie("sloupce", "", time() - 3600);
        setcookie("delitel", "", time() - 3600);
        setcookie("barva", "", time() - 3600);
        unset($_COOKIE["radky"]);
        unset($_COOKIE["sloupce"]);
        unset($_COOKIE["delitel"]);
        unset($_COOKIE["barva"]);
    }

    //nastaveni z cookies, jinak vychozi hodnoty
    $radky = isset($_COOKIE["radky"]) ? (int)$_COOKIE["radky"] : 10;
    $sloupce = isset($_COOKIE["sloupce"]) ? (int)$_COOKIE["sloupce"] : 10;
    $delitel = isset($_COOKIE["delitel"]) ? (int)$_COOKIE["delitel"] : 5;
    $barva = isset($_COOKIE["barva"]) ? htmlspecialchars($_COOKIE["barva"]) : "yellow";

    //odeslany formular -> nove nastaveni + ulozit do cookies
    if(isset($_GET["submit"])) {
        $radky = (int)$_GET["radky"];
        $sloupce = (int)$_GET["sloupce"];
        $delitel = (int)$_GET["delitel"];
        $barva = htmlspecialchars($_GET["barva"]);

        setcookie("radky", $radky, time() + 3600);
        setcookie("sloupce", $sloupce, time() + 3600);
        setcookie("delitel", $delitel, time() + 3600);
        setcookie("barva", $barva, time() + 3600);
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nasobilka</title>

    <style>
        table, td {
            border: 1px solid black;
            border-collapse: collapse;
            text-align: center;
            padding: 4px;
        }
    </style>
</head>
<body>
    <h1>Tabulka nasobilky</h1>

    <form method="get" action="index.php">
        Radky: <input type="number" name="radky" min="1" max="20" required value="<?php echo $radky; ?>">
        Sloupce: <input type="number" name="sloupce" min="1" max="20" required value="<?php echo $sloupce; ?>">
        Zvyraznit delitelne: <input type="number" name="delitel" min="1" required value="<?php echo $delitel; ?>">
        Barva:
        <select name="barva">
            <option value="yellow" <?php echo $barva == "yellow" ? "selected" : ""; ?>>Zluta</option>
            <option value="lightgreen" <?php echo $barva == "lightgreen" ? "selected" : ""; ?>>Zelena</option>
            <option value="lightblue" <?php echo $barva == "lightblue" ? "selected" : ""; ?>>Modra</option>
            <option value="pink" <?php echo $barva == "pink" ? "selected" : ""; ?>>Ruzova</option>
        </select>
        <input type="submit" name="submit" value="Vykreslit">
        <input type="submit" name="reset" value="Reset">
    </form>
    <br>

    <?php
        if($radky < 1 || $sloupce < 1 || $delitel < 1) {
            echo "<p>Spatny vstup.</p>";
        } else {
            echo "<table>";
            for($i = 1; $i <= $radky; $i++) {
                echo "<tr>";
                for($j = 1; $j <= $sloupce; $j++) {
                    $hodnota = $i * $j;

                    //delitelne -> obarvime
                    if($hodnota % $delitel == 0) {
                        echo "<td bgcolor=\"" . $barva . "\">" . $hodnota . "</td>";
                    } else {
                        echo "<td>" . $hodnota . "</td>";
                    }
                }
                echo "</tr>";
            }
            echo "</table>";
        }
    ?>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
