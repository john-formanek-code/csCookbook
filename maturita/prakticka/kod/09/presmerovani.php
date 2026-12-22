<?php
session_start();
if (isset($_POST["jmeno"]) && trim($_POST["jmeno"]) !== "") {
    $_SESSION["jmeno"] = trim($_POST["jmeno"]);
    header("Location: hotovo.php");
    exit;                                       // zbytek skriptu se už nesmí provést
}
?>
