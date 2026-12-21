<?php
    ob_start(); //zapnuti output bufferingu (kvuli header)
    session_start(); //spustime session

    //neni prihlaseny -> zpatky na login
    if(!isset($_SESSION["uzivatel"])) {
        header("Location: login.php");
        exit;
    }

    $_SESSION["navstevy"]++;
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tajna stranka</title>
</head>
<body>
    <h1>Tajna stranka</h1>

    <?php
        echo "<p>Prihlasen: <b>" . $_SESSION["uzivatel"] . "</b></p>";
        echo "<p>Na tajne strance jsi byl " . $_SESSION["navstevy"] . "x</p>";
    ?>

    <p><a href="tajne.php">Obnovit</a> | <a href="logout.php">Odhlasit</a></p>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
