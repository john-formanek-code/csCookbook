<?php
require_once "db.php";

$jmeno    = trim($_POST["jmeno"] ?? "");
$prijmeni = trim($_POST["prijmeni"] ?? "");

if ($jmeno !== "" && $prijmeni !== "") {
    $query = $db->prepare("INSERT INTO autor (jmeno, prijmeni) VALUES (?, ?)");
    $query->execute([$jmeno, $prijmeni]);
    header("Location: autori.php");             // obnovení stránky už nevloží podruhé
    exit;
}
echo "<p>Vyplň jméno i příjmení.</p>\n";
?>
