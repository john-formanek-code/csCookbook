<?php
//zpnu si output buffering
ob_start();
?>

<!DOCTYPE html>
<html>
<head>
</head>
<body>

    <h1>PHP Cookie Test</h1>
    <?php
    echo "Before cookie set. <br>";
    //vytvoreni cookie
    setcookie("name", "value", time() + 3600, "/");
    echo "Cookie set. <br>";

    echo "cookei: " . $_COOKIE["name"];

    setcookie("name", 5, time() + 3600, "/");

    ?>

</body>
</html>

<?php
    //odesle a vycisti output buffer
    ob_end_flush();
?>