<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pong</title>
</head>

<body>
    <h1>Pong</h1>

    <?php
        if(isset($_GET["id"])) {
            //neni prvni navsteva
            $id = htmlspecialchars($_GET["id"]);
        } else {
            //prvni navsteva
            $id = rand(1, 100);
        }

        if(isset($_GET["cnt"])) {
            //neni prvni navsteva
            $cnt = htmlspecialchars($_GET["cnt"]) + 1;            
        } else {
            //prvni navsteva
            $cnt = 0;
        }

        echo "ID: " . $id . "<br>";
        echo "Count: " . $cnt . "<br>";

        echo "<a href=\"ping.php?id=$id&cnt=$cnt\">Go to Ping</a>"

    ?>
</body>
</html>