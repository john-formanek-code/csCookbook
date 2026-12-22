<?php
require_once "db_connect.php";

$login = "admin' -- ";          // tohle napíše útočník do pole login
$heslo = "cokoliv";

$sql = "SELECT * FROM uziv WHERE uziv_login = '$login' AND uziv_heslo = '$heslo'";
echo "Dotaz:      $sql\n";
echo "Slepený:    " . count($db->query($sql)->fetchAll()) . " řádek\n";

$query = $db->prepare("SELECT * FROM uziv WHERE uziv_login = ? AND uziv_heslo = ?");
$query->execute([$login, $heslo]);
echo "Připravený: " . count($query->fetchAll()) . " řádků\n";
