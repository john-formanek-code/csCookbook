<h1>Uložení čtenáře</h1>
<?php
session_start();
require_once "db.php";

$email = $_POST["email"];
$db->query("UPDATE ctenar SET email = '$email' WHERE id_ctenar = " . $_POST["id"]);
echo "<p>Uloženo: $email</p>";
header("Location: ctenari.php");
?>
