<?php
    ob_start(); //zapnuti output bufferingu (kvuli header)
    session_start(); //spustime session

    //uzivatele: jmeno => heslo
    $uzivatele = array(
        "admin" => "admin123",
        "pepa" => "heslo"
    );

    //uz je prihlaseny -> rovnou na tajnou stranku
    if(isset($_SESSION["uzivatel"])) {
        header("Location: tajne.php");
        exit;
    }

    //pocet spatnych pokusu
    if(!isset($_SESSION["spatne"])) {
        $_SESSION["spatne"] = 0;
    }

    $chyba = "";
    $jmeno = "";

    if(isset($_POST["jmeno"]) && isset($_POST["heslo"])) {
        $jmeno = htmlspecialchars($_POST["jmeno"]);
        $heslo = $_POST["heslo"];

        //existuje uzivatel a sedi heslo?
        if(isset($uzivatele[$jmeno]) && $uzivatele[$jmeno] == $heslo) {
            $_SESSION["uzivatel"] = $jmeno;
            $_SESSION["navstevy"] = 0;
            $_SESSION["spatne"] = 0;

            header("Location: tajne.php"); //presmerovani
            exit;
        } else {
            $_SESSION["spatne"]++;
            $chyba = "Spatne jmeno nebo heslo! (spatnych pokusu: " . $_SESSION["spatne"] . ")";
        }
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Prihlaseni</title>
</head>
<body>
    <h1>Prihlaseni</h1>

    <form method="post" action="login.php">
        <input type="text" name="jmeno" placeholder="Jmeno" required value="<?php echo $jmeno; ?>"><br>
        <input type="password" name="heslo" placeholder="Heslo" required><br>
        <input type="submit" value="Prihlasit">
    </form>

    <?php
        if($chyba != "") {
            echo "<p style=\"color: red\">" . $chyba . "</p>";
        }
    ?>

    <p><a href="tajne.php">Tajna stranka</a> (bez prihlaseni te vrati sem)</p>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
