<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hadani cisla</title>
</head>
<body>
    <h1>Hadani cisla</h1>
    <p>Myslim si cislo od 1 do 100. Hadej!</p>

    <!-- action="index.php" (ne ""), aby se v URL nedrzelo ?reset=... z minula -->
    <form method="post" action="index.php">
        <input type="number" name="tip" min="1" max="100" required placeholder="Tvuj tip" autofocus>
        <input type="submit" value="Tipnout">
    </form>

    <?php
        if(isset($_GET["reset"])) {
            //nova hra - smazeme tajne cislo, nize se vymysli nove
            unset($_SESSION["cislo"]);
        }

        //nemame tajne cislo -> nova hra
        if(!isset($_SESSION["cislo"])) {
            $_SESSION["cislo"] = rand(1, 100);
            $_SESSION["pokusy"] = 0;
            $_SESSION["tipy"] = array();
        }

        //nejlepsi vysledek (nejmene pokusu) je v cookie
        if(isset($_COOKIE["nejlepsi"])) {
            $nejlepsi = (int)$_COOKIE["nejlepsi"];
        } else {
            $nejlepsi = 0; //0 = jeste nikdo nevyhral
        }

        if(isset($_POST["tip"])) {
            $tip = (int)$_POST["tip"];
            $_SESSION["pokusy"]++;
            $_SESSION["tipy"][] = $tip; //pridame tip na konec pole

            if($tip < $_SESSION["cislo"]) {
                echo "<p><b>Moje cislo je VETSI.</b></p>";
            } else if($tip > $_SESSION["cislo"]) {
                echo "<p><b>Moje cislo je MENSI.</b></p>";
            } else {
                echo "<p><b>Uhodl jsi! Cislo bylo " . $_SESSION["cislo"] . ", pocet pokusu: " . $_SESSION["pokusy"] . "</b></p>";

                //novy rekord?
                if($nejlepsi == 0 || $_SESSION["pokusy"] < $nejlepsi) {
                    $nejlepsi = $_SESSION["pokusy"];
                    setcookie("nejlepsi", $nejlepsi, time() + 3600 * 24 * 30); //30 dni
                    echo "<p>Novy rekord!</p>";
                }

                //smazeme cislo -> pri dalsim tipu uz se hraje nova hra
                unset($_SESSION["cislo"]);
                echo "<p>Myslim si nove cislo, muzes hadat dal.</p>";
            }
        }

        echo "<p>Pocet pokusu: " . $_SESSION["pokusy"] . "</p>";

        echo "<p>Tvoje tipy: ";
        for($i = 0; $i < count($_SESSION["tipy"]); $i++) {
            echo $_SESSION["tipy"][$i] . " ";
        }
        echo "</p>";

        echo "<p>Nejlepsi vysledek: " . ($nejlepsi == 0 ? "zatim zadny" : $nejlepsi . " pokusu") . "</p>";
    ?>

    <form method="get" action="">
        <input type="submit" name="reset" value="Nova hra" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
