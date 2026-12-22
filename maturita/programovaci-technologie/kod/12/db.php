<?php
try {
    $db = new PDO("mysql:host=localhost;dbname=knihovna;charset=utf8mb4", "root", "");
    $db->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
} catch (PDOException $e) {
    die("Databáze není dostupná.");
}
?>
