<?php
    ob_start(); //zapnuti output bufferingu (kvuli header)
    session_start(); //spustime session

    //prisla data z kroku 1 -> ulozime do session
    if(isset($_POST["jmeno"]) && isset($_POST["prijmeni"])) {
        $_SESSION["jmeno"] = htmlspecialchars($_POST["jmeno"]);
        $_SESSION["prijmeni"] = htmlspecialchars($_POST["prijmeni"]);
    }

    //krok 1 jeste nebyl vyplneny -> zpatky na krok 1
    if(!isset($_SESSION["jmeno"])) {
        header("Location: krok1.php");
        exit;
    }

    //kdyz se uzivatel vrati zpet, formular bude predvyplneny
    $vek = isset($_SESSION["vek"]) ? $_SESSION["vek"] : "";
    $obor = isset($_SESSION["obor"]) ? $_SESSION["obor"] : "IT";
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrace - krok 2</title>
</head>
<body>
    <h1>Registrace - krok 2 ze 3</h1>

    <p>Ahoj, <?php echo $_SESSION["jmeno"]; ?>!</p>

    <form method="post" action="krok3.php">
        Vek: <input type="number" name="vek" min="1" max="120" required value="<?php echo $vek; ?>"><br>
        Obor:
        <select name="obor">
            <option value="IT" <?php echo $obor == "IT" ? "selected" : ""; ?>>IT</option>
            <option value="Strojirenstvi" <?php echo $obor == "Strojirenstvi" ? "selected" : ""; ?>>Strojirenstvi</option>
            <option value="Elektrotechnika" <?php echo $obor == "Elektrotechnika" ? "selected" : ""; ?>>Elektrotechnika</option>
        </select><br>
        <input type="submit" value="Dalsi">
    </form>

    <p><a href="krok1.php">Zpet na krok 1</a></p>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
