<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    if(isset($_GET["reset"])) {
        //zpet na cervenou
        unset($_SESSION["stav"]);
        unset($_SESSION["prepnuti"]);
    }

    //nacteme stav ze session, jinak zaciname cervenou (stav 0)
    if(isset($_SESSION["stav"])) {
        $stav = $_SESSION["stav"];
    } else {
        $stav = 0;
    }

    if(isset($_SESSION["prepnuti"])) {
        $prepnuti = $_SESSION["prepnuti"];
    } else {
        $prepnuti = 0;
    }

    //tlacitko Dalsi -> dalsi stav (0 -> 1 -> 2 -> 3 -> 0 ...)
    if(isset($_GET["dalsi"])) {
        $stav++;
        if($stav > 3) {
            $stav = 0;
        }
        $prepnuti++;
    }

    $_SESSION["stav"] = $stav;
    $_SESSION["prepnuti"] = $prepnuti;

    //vsechna svetla zhasnuta, rozsvitime podle stavu
    $cervena = "gray";
    $oranzova = "gray";
    $zelena = "gray";

    switch($stav) {
        case 0:
            $cervena = "red";
            $popis = "Stuj";
            break;

        case 1:
            $cervena = "red";
            $oranzova = "orange";
            $popis = "Priprav se";
            break;

        case 2:
            $zelena = "green";
            $popis = "Volno";
            break;

        case 3:
            $oranzova = "orange";
            $popis = "Pozor";
            break;
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Semafor</title>

    <style>
        table, td {
            border: 1px solid black;
            text-align: center;
        }
        td {
            width: 60px;
            height: 60px;
        }
    </style>
</head>
<body>
    <h1>Semafor</h1>

    <table>
        <tr>
            <td bgcolor="<?php echo $cervena; ?>"></td>
        </tr>
        <tr>
            <td bgcolor="<?php echo $oranzova; ?>"></td>
        </tr>
        <tr>
            <td bgcolor="<?php echo $zelena; ?>"></td>
        </tr>
    </table>

    <p>Stav: <b><?php echo $popis; ?></b></p>
    <p>Pocet prepnuti: <?php echo $prepnuti; ?></p>

    <form method="get" action="">
        <input type="submit" name="dalsi" value="Dalsi" />
        <input type="submit" name="reset" value="Reset" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
