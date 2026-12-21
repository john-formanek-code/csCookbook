<?php
//zapnuti output bufferingu
ob_start();
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ping - cookies</title>
</head>

<body>
    <h1>Ping</h1>

    <?php
        if(isset($_GET["reset"])){
            //vyresetujeme cookies
            unset($_COOKIE["id"]);
            unset($_COOKIE["count"]);
        }

        if(isset($_COOKIE["id"])) {
            //nejsme tu poprve - nacteme ID z cookies
            $id = $_COOKIE["id"];
        } else {
            //jsme tu poprve
            $id = rand(1, 100);
            setcookie("id", $id, time() + 3600, "/");
        }

        if(isset($_COOKIE["count"])) {
            //nejsme tu poprve - nacteme COUNT z cookies
            $cnt = $_COOKIE["count"];

            $cnt++;
        } else {
            //jsme tu poprve
            $cnt = 1;            
        }        
        setcookie("count", $cnt, time() + 3600, "/");
        

        echo "ID: " . $id . "<br>";
        echo "Count: " . $cnt . "<br>";
    ?>

    <a href=".\pong.php">Pong</a>
    <br>
    <form action="" method="get">
        <input type="submit" name="reset" value="Reset">
    </form>
</body>
</html>
<?php
//vyplachnuti output bufferu
ob_end_flush();
?>