<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kostka</title>

    <style>
        table, td, th {
            border: 1px solid black;
            border-collapse: collapse;
            padding: 4px;
        }
    </style>
</head>
<body>
    <h1>Hazeni kostkou</h1>

    <?php
        if(isset($_GET["reset"])) {
            unset($_SESSION["statistika"]);
            unset($_SESSION["posledni"]);
        }

        //prvni navsteva -> statistika samych nul (index 1 az 6)
        if(!isset($_SESSION["statistika"])) {
            $_SESSION["statistika"] = array();
            for($i = 1; $i <= 6; $i++) {
                $_SESSION["statistika"][$i] = 0;
            }
            $_SESSION["posledni"] = 0;
        }

        //hod
        if(isset($_POST["pocet"])) {
            $pocet = (int)$_POST["pocet"];

            for($i = 0; $i < $pocet; $i++) {
                $hod = rand(1, 6);
                $_SESSION["statistika"][$hod]++;
                $_SESSION["posledni"] = $hod;
            }
        }

        //celkovy pocet hodu a soucet
        $celkem = 0;
        $soucet = 0;
        for($i = 1; $i <= 6; $i++) {
            $celkem += $_SESSION["statistika"][$i];
            $soucet += $i * $_SESSION["statistika"][$i];
        }

        echo "<p>Posledni hod: <b>" . ($_SESSION["posledni"] == 0 ? "-" : $_SESSION["posledni"]) . "</b></p>";
        echo "<p>Celkem hodu: " . $celkem . "</p>";
        echo "<p>Prumer: " . ($celkem == 0 ? "-" : round($soucet / $celkem, 2)) . "</p>";

        echo "<table>";
        echo "<tr><th>Cislo</th><th>Kolikrat</th><th>Procent</th><th>Graf</th></tr>";
        for($i = 1; $i <= 6; $i++) {
            $kolikrat = $_SESSION["statistika"][$i];
            $procent = ($celkem == 0 ? 0 : round($kolikrat / $celkem * 100, 1));

            echo "<tr>";
            echo "<td>" . $i . "</td>";
            echo "<td>" . $kolikrat . "</td>";
            echo "<td>" . $procent . " %</td>";
            //sloupec grafu - sirka podle procent
            echo "<td><div style=\"background-color: blue; height: 15px; width: " . ($procent * 3) . "px\"></div></td>";
            echo "</tr>";
        }
        echo "</table>";
    ?>
    <br>

    <form method="post" action="index.php">
        Pocet hodu: <input type="number" name="pocet" min="1" max="1000" value="1" required>
        <input type="submit" value="Hodit">
    </form>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Reset" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
