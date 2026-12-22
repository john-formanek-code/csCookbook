<?php
require_once "db.php";

$email = "' OR '1'='1";                         // tohle útočník napíše do políčka

$sql = "SELECT * FROM ctenar WHERE email = '$email'";
echo $sql . "\n";
echo "Slepený dotaz: " . count($db->query($sql)->fetchAll()) . " čtenáři\n";

$query = $db->prepare("SELECT * FROM ctenar WHERE email = ?");
$query->execute([$email]);
echo "Připravený dotaz: " . count($query->fetchAll()) . " čtenářů\n";
?>
