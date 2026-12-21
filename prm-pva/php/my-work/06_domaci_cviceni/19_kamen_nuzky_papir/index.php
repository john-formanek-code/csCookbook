<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kamen nuzky papir</title>
</head>
<body>
    <h1>Kamen, nuzky, papir</h1>

    <!-- tri tlacitka se stejnym name -> posle se jen to, na ktere se kliklo -->
    <form method="post" action="index.php">
        <input type="submit" name="volba" value="kamen">
        <input type="submit" name="volba" value="nuzky">
        <input type="submit" name="volba" value="papir">
    </form>

    <?php
        if(isset($_GET["reset"])) {
            unset($_SESSION["vyhry"]);
            unset($_SESSION["prohry"]);
            unset($_SESSION["remizy"]);
        }

        //prvni navsteva -> skore 0:0
        if(!isset($_SESSION["vyhry"])) {
            $_SESSION["vyhry"] = 0;
            $_SESSION["prohry"] = 0;
            $_SESSION["remizy"] = 0;
        }

        if(isset($_POST["volba"])) {
            $hrac = $_POST["volba"];

            //jen povolene volby
            if($hrac == "kamen" || $hrac == "nuzky" || $hrac == "papir") {
                //pocitac vybere nahodne
                $moznosti = array("kamen", "nuzky", "papir");
                $pocitac = $moznosti[rand(0, 2)];

                if($hrac == $pocitac) {
                    $vysledek = "Remiza!";
                    $_SESSION["remizy"]++;
                } else if(($hrac == "kamen" && $pocitac == "nuzky") || ($hrac == "nuzky" && $pocitac == "papir") || ($hrac == "papir" && $pocitac == "kamen")) {
                    $vysledek = "Vyhral jsi!";
                    $_SESSION["vyhry"]++;
                } else {
                    $vysledek = "Prohral jsi!";
                    $_SESSION["prohry"]++;
                }

                echo "<p>Ty: <b>" . $hrac . "</b>, pocitac: <b>" . $pocitac . "</b></p>";
                echo "<h2>" . $vysledek . "</h2>";
            }
        }

        $celkem = $_SESSION["vyhry"] + $_SESSION["prohry"] + $_SESSION["remizy"];

        echo "<p>Vyhry: " . $_SESSION["vyhry"] . "<br>";
        echo "Prohry: " . $_SESSION["prohry"] . "<br>";
        echo "Remizy: " . $_SESSION["remizy"] . "<br>";
        echo "Odehrano: " . $celkem . "</p>";
        echo "<p>Uspesnost: " . ($celkem == 0 ? "-" : round($_SESSION["vyhry"] / $celkem * 100) . " %") . "</p>";
    ?>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Nova hra">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
