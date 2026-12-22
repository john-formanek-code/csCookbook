<?php
session_start();
require_once "db.php";

$email = trim($_POST["email"] ?? "");
if (!isset($_SESSION["id"]) || !filter_var($email, FILTER_VALIDATE_EMAIL)) {
    die("Přihlas se a zadej platný e-mail.");
}
$query = $db->prepare("UPDATE ctenar SET email = ? WHERE id_ctenar = ?");
$query->execute([$email, $_SESSION["id"]]);
header("Location: ctenari.php");
exit;
?>
