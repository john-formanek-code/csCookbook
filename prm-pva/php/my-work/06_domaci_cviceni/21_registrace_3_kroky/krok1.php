<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session

    if(isset($_GET["reset"])) {
        //zaciname znovu - smazeme vsechno
        unset($_SESSION["jmeno"]);
        unset($_SESSION["prijmeni"]);
        unset($_SESSION["vek"]);
        unset($_SESSION["obor"]);
    }

    //kdyz se uzivatel vrati zpet, formular bude predvyplneny
    $jmeno = isset($_SESSION["jmeno"]) ? $_SESSION["jmeno"] : "";
    $prijmeni = isset($_SESSION["prijmeni"]) ? $_SESSION["prijmeni"] : "";
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrace - krok 1</title>
</head>
<body>
    <h1>Registrace - krok 1 ze 3</h1>

    <!-- data se poslou na dalsi stranku, ta je ulozi do session -->
    <form method="post" action="krok2.php">
        Jmeno: <input type="text" name="jmeno" required value="<?php echo $jmeno; ?>"><br>
        Prijmeni: <input type="text" name="prijmeni" required value="<?php echo $prijmeni; ?>"><br>
        <input type="submit" value="Dalsi">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
