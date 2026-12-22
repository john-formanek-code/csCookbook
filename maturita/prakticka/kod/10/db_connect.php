<?php
$dsn = "mysql:host=localhost;dbname=knihovna;charset=utf8mb4";

try {
    $db = new PDO($dsn, "root", "");
    $db->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    $db->setAttribute(PDO::ATTR_DEFAULT_FETCH_MODE, PDO::FETCH_ASSOC);
} catch(PDOException $e) {
    die("Připojení selhalo: " . $e->getMessage());
}
