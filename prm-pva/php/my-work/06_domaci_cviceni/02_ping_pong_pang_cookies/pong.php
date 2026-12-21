<?php
    ob_start(); //zapnuti output bufferingu (setcookie pujde i po vypisu HTML)

    $thisPage = "pong";
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pong - cookies</title>
</head>
<body>
    <h1>Pong</h1>

    <?php
        if(isset($_GET["reset"])) {
            //smazeme cookies v prohlizeci - zaporny cas expirace
            setcookie("id", "", time() - 3600);
            setcookie("count", "", time() - 3600);
            setcookie("lastPage", "", time() - 3600);
            setcookie("ping", "", time() - 3600);
            setcookie("pong", "", time() - 3600);
            setcookie("pang", "", time() - 3600);

            //a smazeme je i z pole $_COOKIE, aby se s nimi uz ted nepocitalo
            unset($_COOKIE["id"]);
            unset($_COOKIE["count"]);
            unset($_COOKIE["lastPage"]);
            unset($_COOKIE["ping"]);
            unset($_COOKIE["pong"]);
            unset($_COOKIE["pang"]);
        }

        //odkud jsme prisli
        if(isset($_COOKIE["lastPage"])) {
            $lastPage = $_COOKIE["lastPage"];
        } else {
            $lastPage = "unknown";
        }

        //ID - vygenerujeme jen pri prvni navsteve
        if(isset($_COOKIE["id"])) {
            $id = $_COOKIE["id"];
        } else {
            $id = rand(100, 1000);
            setcookie("id", $id, time() + 3600);
        }

        //celkovy pocet - zvetsime jen kdyz jsme prisli z jine stranky
        if(isset($_COOKIE["count"])) {
            $count = (int)$_COOKIE["count"];
            $count += ($thisPage != $lastPage ? 1 : 0);
        } else {
            $count = 1;
        }
        setcookie("count", $count, time() + 3600);

        //pocet navstev teto stranky (pocita se i F5)
        if(isset($_COOKIE[$thisPage])) {
            $visits = (int)$_COOKIE[$thisPage] + 1;
        } else {
            $visits = 1;
        }
        setcookie($thisPage, $visits, time() + 3600);
        //setcookie se do $_COOKIE propise az pri dalsim nacteni -> zapiseme si to tam rucne
        $_COOKIE[$thisPage] = $visits;

        //navstevy vsech stranek (kdyz tam jeste nebyl -> 0)
        $ping = isset($_COOKIE["ping"]) ? $_COOKIE["ping"] : 0;
        $pong = isset($_COOKIE["pong"]) ? $_COOKIE["pong"] : 0;
        $pang = isset($_COOKIE["pang"]) ? $_COOKIE["pang"] : 0;

        echo "<p>ID: " . $id . "</p>";
        echo "<p>COUNT: " . $count . "</p>";
        echo "<p>LAST PAGE: " . $lastPage . "</p>";
        echo "<p>Ping: " . $ping . "x, Pong: " . $pong . "x, Pang: " . $pang . "x</p>";

        setcookie("lastPage", $thisPage, time() + 3600);
    ?>

    <p><a href="ping.php">Ping</a> | <a href="pang.php">Pang</a></p>
    <form method="get" action="">
        <input type="submit" name="reset" value="Reset" />
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
