<?php
session_start();
if (isset($_GET["reset"])) {
    unset($_SESSION["id"], $_SESSION["pocet"]);
}
if (!isset($_SESSION["id"])) {                  // první návštěva
    $_SESSION["id"] = rand(0, 1000);
    $_SESSION["pocet"] = 0;
}
$_SESSION["pocet"]++;

echo "<p>ID: " . $_SESSION["id"] . ", počet: " . $_SESSION["pocet"] . "</p>\n";
echo "<p><a href=\"pong.php\">Pong</a> <a href=\"?reset=1\">Reset</a></p>\n";
?>
