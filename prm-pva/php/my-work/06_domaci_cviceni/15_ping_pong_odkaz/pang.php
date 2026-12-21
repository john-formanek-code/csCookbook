<?php
    $thisPage = "pang";
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pang - odkaz</title>
</head>
<body>
    <h1>Pang</h1>

    <?php
        //ID - kdyz prislo v odkazu, pouzijeme ho, jinak je to prvni navsteva
        if(isset($_GET["id"])) {
            $id = (int)$_GET["id"];
        } else {
            $id = rand(100, 1000);
        }

        //pocet prechodu - prisel v odkazu -> o 1 vetsi
        if(isset($_GET["cnt"])) {
            $cnt = (int)$_GET["cnt"] + 1;
        } else {
            $cnt = 1;
        }

        //odkud jsme prisli
        if(isset($_GET["last"])) {
            $lastPage = htmlspecialchars($_GET["last"]);
        } else {
            $lastPage = "unknown";
        }

        echo "<p>ID: " . $id . "</p>";
        echo "<p>COUNT: " . $cnt . "</p>";
        echo "<p>LAST PAGE: " . $lastPage . "</p>";

        //vsechno posleme dal v odkazu, jinak by se to ztratilo
        $data = "id=" . $id . "&cnt=" . $cnt . "&last=" . $thisPage;
        echo "<p><a href=\"ping.php?" . $data . "\">Ping</a> | <a href=\"pong.php?" . $data . "\">Pong</a></p>";
    ?>

    <form method="get" action="">
        <input type="submit" name="reset" value="Reset">
    </form>
</body>
</html>
