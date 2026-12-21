<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    //nabidka zbozi: nazev => cena
    $zbozi = array(
        "Rohlik" => 3,
        "Mleko" => 25,
        "Chleba" => 45,
        "Maslo" => 60
    );
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kosik</title>

    <style>
        table, td, th {
            border: 1px solid black;
            border-collapse: collapse;
            padding: 4px;
        }
    </style>
</head>
<body>
    <?php
        if(isset($_GET["reset"])) {
            //vysypat kosik
            unset($_SESSION["kosik"]);
        }

        //prvni navsteva -> prazdny kosik (pole nazev => pocet kusu)
        if(!isset($_SESSION["kosik"])) {
            $_SESSION["kosik"] = array();
        }

        //pridani 1 kusu
        if(isset($_GET["pridat"])) {
            $nazev = $_GET["pridat"];

            if(isset($zbozi[$nazev])) { //takove zbozi existuje
                if(isset($_SESSION["kosik"][$nazev])) {
                    $_SESSION["kosik"][$nazev]++;
                } else {
                    $_SESSION["kosik"][$nazev] = 1;
                }
            }
        }

        //odebrani 1 kusu
        if(isset($_GET["odebrat"])) {
            $nazev = $_GET["odebrat"];

            if(isset($_SESSION["kosik"][$nazev])) {
                $_SESSION["kosik"][$nazev]--;

                //0 kusu -> uplne pryc z kosiku
                if($_SESSION["kosik"][$nazev] == 0) {
                    unset($_SESSION["kosik"][$nazev]);
                }
            }
        }
    ?>

    <h1>Nabidka</h1>
    <table>
        <tr><th>Zbozi</th><th>Cena</th><th></th></tr>
        <?php
            foreach($zbozi as $nazev => $cena) {
                echo "<tr>";
                echo "<td>" . $nazev . "</td>";
                echo "<td>" . $cena . " Kc</td>";
                echo "<td><a href=\"index.php?pridat=" . $nazev . "\">Pridat do kosiku</a></td>";
                echo "</tr>";
            }
        ?>
    </table>

    <h1>Kosik</h1>
    <?php
        if(count($_SESSION["kosik"]) == 0) {
            echo "<p>Kosik je prazdny.</p>";
        } else {
            $celkem = 0;

            echo "<table>";
            echo "<tr><th>Zbozi</th><th>Kusu</th><th>Cena</th><th></th></tr>";

            foreach($_SESSION["kosik"] as $nazev => $kusu) {
                $cena = $zbozi[$nazev] * $kusu;
                $celkem += $cena;

                echo "<tr>";
                echo "<td>" . $nazev . "</td>";
                echo "<td>" . $kusu . "</td>";
                echo "<td>" . $cena . " Kc</td>";
                echo "<td><a href=\"index.php?odebrat=" . $nazev . "\">Odebrat 1 ks</a></td>";
                echo "</tr>";
            }

            echo "</table>";
            echo "<p>Celkem: <b>" . $celkem . " Kc</b></p>";
        }
    ?>

    <form method="get" action="index.php">
        <input type="submit" name="reset" value="Vysypat kosik" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
