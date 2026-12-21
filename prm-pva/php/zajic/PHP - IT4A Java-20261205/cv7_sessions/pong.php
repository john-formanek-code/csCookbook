<?php
    ob_start(); //neni povinne
    session_start(); //spustime session (pridelime session)

    $thisPage = "pong";
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pong</title>
</head>
<body>
    <?php
        if(isset($_GET["reset"])) {
            unset($_SESSION["id"]);
            unset($_SESSION["count"]);
            unset($_SESSION["lastPage"]);
        }

        if(isset($_SESSION["lastPage"])) {
            $lastPage = $_SESSION["lastPage"];
        } else {
            $lastPage = "unknown";
        }

        if(isset($_SESSION["id"])){
            //mame zaznam ID v super.glob. poli _SESSION
            //ulozime si ho do $id
            $id = $_SESSION["id"];
        } else {
            //nemam zaznam ID v super.glob. poli _SESSION
            //vygenerujem nove
            $id = rand(100, 1000);
            $_SESSION["id"] = $id;
        }

        if(isset($_SESSION["count"])) {
            //mame zaznam COUNT v super.glob. poli _SESSION
            //zvetsime count
            $count = $_SESSION["count"];
            $count += ($thisPage != $lastPage? 1 : 0);
        } else {
            //nemame zaznam COUNT v super.glob. poli _SESSION
            $count = 1;
        }
        $_SESSION["count"] = $count;
        

        echo "<p> ID: " . $id . "</p>";
        echo "<p> COUNT: " . $count . "</p>";
        echo "<p> LAST PAGE: " . $lastPage . "</p>";

        $_SESSION["lastPage"] = $thisPage;
    ?>

    <p><a href="ping.php">Ping</a></p>
    <form method="get" action="">
        <input type="submit" name="reset" value="Reset" />
    </form>
    
</body>
</html>
<?php
    ob_end_flush();
?>