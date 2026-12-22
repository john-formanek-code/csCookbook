<?php
session_start();
if (!isset($_SESSION["ctenar"])) {              // nikdo se nepřihlásil
    header("Location: prihlaseni.php");
    exit;
}
echo "<p>Vítej, " . htmlspecialchars($_SESSION["ctenar"]) . ".</p>\n";
?>
