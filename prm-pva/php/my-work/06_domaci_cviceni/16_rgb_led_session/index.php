<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    if(isset($_GET["reset"])) {
        //zhasneme LED a vynulujeme pocty
        unset($_SESSION["color"]);
        unset($_SESSION["pocty"]);
    }

    //prvni navsteva -> LED nesviti, vsechny pocty 0
    if(!isset($_SESSION["pocty"])) {
        $_SESSION["color"] = "white";
        $_SESSION["pocty"] = array("white" => 0, "red" => 0, "green" => 0, "blue" => 0);
    }

    //odeslany formular s vybranou barvou
    if(isset($_GET["color"])) {
        $color = $_GET["color"];

        //jen barvy, ktere zname (do URL si nekdo muze napsat cokoliv)
        if(isset($_SESSION["pocty"][$color])) {
            $_SESSION["color"] = $color;
            $_SESSION["pocty"][$color]++;
        }
    }

    //barva, kterou LED ted sviti
    $color = $_SESSION["color"];
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>RGB Led - session</title>

    <style>
        table, td {
            border: 1px solid black;
            text-align: center;
        }
        td {
            width: 80px;
            height: 80px;
        }
    </style>
</head>
<body>
    <table>
        <tr>
            <th>RGB Led</th>
        </tr>
        <tr>
            <td bgcolor="<?php echo $color; ?>"></td>
        </tr>
    </table>

    <form action="" method="GET">
        <label for="white">Off</label>
        <input type="radio" name="color" id="white" value="white" <?php echo $color == "white" ? "checked" : ""; ?> />

        <label for="red">Red</label>
        <input type="radio" name="color" id="red" value="red" <?php echo $color == "red" ? "checked" : ""; ?> />

        <label for="green">Green</label>
        <input type="radio" name="color" id="green" value="green" <?php echo $color == "green" ? "checked" : ""; ?> />

        <label for="blue">Blue</label>
        <input type="radio" name="color" id="blue" value="blue" <?php echo $color == "blue" ? "checked" : ""; ?> />
        <br>
        <input type="submit" name="submit" value="submit"/>
    </form>

    <form action="" method="GET">
        <input type="submit" name="reset" value="Reset"/>
    </form>

    <h3>Kolikrat byla barva vybrana</h3>
    <?php
        foreach($_SESSION["pocty"] as $barva => $pocet) {
            echo $barva . ": " . $pocet . "x<br>";
        }
    ?>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
