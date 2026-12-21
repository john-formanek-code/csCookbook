<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    //nacteni - kdyz tam nic neni, zaciname od 0
    $pocetSession = isset($_SESSION["pocet"]) ? $_SESSION["pocet"] : 0;
    $pocetCookie = isset($_COOKIE["pocet"]) ? (int)$_COOKIE["pocet"] : 0;

    //kliknuti na tlacitko - obe pocitadla se zmeni stejne
    if(isset($_GET["akce"])) {
        switch($_GET["akce"]) {
            case "Pridat":
                $pocetSession++;
                $pocetCookie++;
                break;

            case "Ubrat":
                $pocetSession--;
                $pocetCookie--;
                break;

            case "Vynulovat":
                $pocetSession = 0;
                $pocetCookie = 0;
                break;
        }
    }

    //ulozeni - session do zavreni prohlizece, cookie na 1 den
    $_SESSION["pocet"] = $pocetSession;
    setcookie("pocet", $pocetCookie, time() + 3600 * 24);
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pocitadlo - session vs cookie</title>

    <style>
        table, td, th {
            border: 1px solid black;
            border-collapse: collapse;
            padding: 8px;
            text-align: center;
        }
    </style>
</head>
<body>
    <h1>Pocitadlo</h1>

    <table>
        <tr><th>Session</th><th>Cookie</th></tr>
        <tr><td><?php echo $pocetSession; ?></td><td><?php echo $pocetCookie; ?></td></tr>
    </table>
    <br>

    <form method="get" action="index.php">
        <input type="submit" name="akce" value="Pridat">
        <input type="submit" name="akce" value="Ubrat">
        <input type="submit" name="akce" value="Vynulovat">
    </form>

    <p>Zavri prohlizec a otevri stranku znovu: session bude 0, cookie zustane.</p>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
