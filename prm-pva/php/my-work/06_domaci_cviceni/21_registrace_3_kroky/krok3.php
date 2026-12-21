<?php
    ob_start(); //zapnuti output bufferingu (kvuli header)
    session_start(); //spustime session

    //prisla data z kroku 2 -> ulozime do session
    if(isset($_POST["vek"]) && isset($_POST["obor"])) {
        $_SESSION["vek"] = (int)$_POST["vek"];
        $_SESSION["obor"] = htmlspecialchars($_POST["obor"]);
    }

    //nekdo sem skocil primo -> vratime ho na krok, kde chybi data
    if(!isset($_SESSION["jmeno"])) {
        header("Location: krok1.php");
        exit;
    }
    if(!isset($_SESSION["vek"])) {
        header("Location: krok2.php");
        exit;
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registrace - shrnuti</title>

    <style>
        table, td {
            border: 1px solid black;
            border-collapse: collapse;
            padding: 4px;
        }
    </style>
</head>
<body>
    <h1>Registrace - krok 3 ze 3 (shrnuti)</h1>

    <table>
        <tr><td>Jmeno</td><td><?php echo $_SESSION["jmeno"]; ?></td></tr>
        <tr><td>Prijmeni</td><td><?php echo $_SESSION["prijmeni"]; ?></td></tr>
        <tr><td>Vek</td><td><?php echo $_SESSION["vek"]; ?></td></tr>
        <tr><td>Obor</td><td><?php echo $_SESSION["obor"]; ?></td></tr>
    </table>

    <p><?php echo $_SESSION["vek"] >= 18 ? "Jsi plnolety." : "Nejsi plnolety."; ?></p>

    <p><a href="krok1.php">Upravit krok 1</a> | <a href="krok2.php">Upravit krok 2</a></p>

    <form method="get" action="krok1.php">
        <input type="submit" name="reset" value="Zacit znovu">
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
