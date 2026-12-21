<?php
    ob_start(); //zapnuti output bufferingu
    session_start(); //spustime session (pridelime session)

    $thisPage = "pang";
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pang</title>
</head>
<body>
    <h1>Pang</h1>

    <?php
        if(isset($_GET["reset"])) {
            //smazeme vsechno ze session
            unset($_SESSION["id"]);
            unset($_SESSION["count"]);
            unset($_SESSION["lastPage"]);
            unset($_SESSION["ping"]);
            unset($_SESSION["pong"]);
            unset($_SESSION["pang"]);
        }

        //odkud jsme prisli
        if(isset($_SESSION["lastPage"])) {
            $lastPage = $_SESSION["lastPage"];
        } else {
            $lastPage = "unknown";
        }

        //ID - vygenerujeme jen pri prvni navsteve
        if(isset($_SESSION["id"])) {
            $id = $_SESSION["id"];
        } else {
            $id = rand(100, 1000);
            $_SESSION["id"] = $id;
        }

        //celkovy pocet - zvetsime jen kdyz jsme prisli z jine stranky
        if(isset($_SESSION["count"])) {
            $count = $_SESSION["count"];
            $count += ($thisPage != $lastPage ? 1 : 0);
        } else {
            $count = 1;
        }
        $_SESSION["count"] = $count;

        //pocet navstev teto stranky (pocita se i F5)
        if(isset($_SESSION[$thisPage])) {
            $_SESSION[$thisPage]++;
        } else {
            $_SESSION[$thisPage] = 1;
        }

        //navstevy vsech stranek (kdyz tam jeste nebyl -> 0)
        $ping = isset($_SESSION["ping"]) ? $_SESSION["ping"] : 0;
        $pong = isset($_SESSION["pong"]) ? $_SESSION["pong"] : 0;
        $pang = isset($_SESSION["pang"]) ? $_SESSION["pang"] : 0;

        echo "<p>ID: " . $id . "</p>";
        echo "<p>COUNT: " . $count . "</p>";
        echo "<p>LAST PAGE: " . $lastPage . "</p>";
        echo "<p>Ping: " . $ping . "x, Pong: " . $pong . "x, Pang: " . $pang . "x</p>";

        $_SESSION["lastPage"] = $thisPage;
    ?>

    <p><a href="ping.php">Ping</a> | <a href="pong.php">Pong</a></p>
    <form method="get" action="">
        <input type="submit" name="reset" value="Reset" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
