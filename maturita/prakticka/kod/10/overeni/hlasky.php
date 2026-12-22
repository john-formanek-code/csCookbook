<?php
// Skutečné texty chybových hlášek PDO a PHP, ze kterých vychází kapitola.
require_once "db_connect.php";
$zkus = function($popis, $co) use(&$db) {
    try { $co($db); echo "$popis: bez chyby\n"; }
    catch(Throwable $e) { echo "$popis: " . get_class($e) . ": " . preg_replace("~'@'[^']+~", "'@'localhost", $e->getMessage()) . "\n"; }
};
$dsn = "mysql:host=localhost;dbname=knihovna";
$zkus("špatné heslo", fn() => new PDO($dsn, "root", "spatne"));
$zkus("špatná databáze", fn() => new PDO("mysql:host=localhost;dbname=knihovnna", "root", ""));
$zkus("server neběží", fn() => new PDO("mysql:host=127.0.0.1;port=3398;dbname=knihovna", "root", "x"));
$zkus("tabulka", fn($db) => $db->query("SELECT * FROM knihy"));
$zkus("sloupec", fn($db) => $db->query("SELECT nazef FROM kniha"));
$zkus("syntaxe", fn($db) => $db->query("SELECT nazev FORM kniha"));
$zkus("málo hodnot", fn($db) => $db->prepare("SELECT 1 FROM kniha WHERE nazev = ? AND rok = ?")->execute(["a"]));
$zkus("LIMIT přes execute", fn($db) => $db->prepare("SELECT nazev FROM kniha LIMIT ?")->execute([4]));
$zkus("duplicita", fn($db) => $db->exec("INSERT INTO ctenar (jmeno, prijmeni, email) VALUES ('A', 'B', 'eva@example.cz')"));
$zkus("mazání rodiče", fn($db) => $db->exec("DELETE FROM kniha WHERE id_kniha = 1"));
$zkus("neexistující rodič", fn($db) => $db->exec("INSERT INTO vypujcka (id_kniha, id_ctenar, pujceno) VALUES (1, 999, '2026-12-01')"));
$zkus("NULL", fn($db) => $db->exec("INSERT INTO kniha (nazev, cena) VALUES (NULL, 1)"));
$zkus("dlouhý hash", function($db) { $db->exec("CREATE TEMPORARY TABLE t (h VARCHAR(50))");
    $db->prepare("INSERT INTO t VALUES (?)")->execute([password_hash("a", PASSWORD_DEFAULT)]); });
$zkus("neexistující spojení", function() { $nic = null; $nic->prepare("SELECT 1"); });
$zkus("id bez dolaru", function() { return id == ""; });
$zkus("FETCH", function() { return PDO::FET; });
$zkus("fetch vrátil false", function($db) { $r = $db->query("SELECT * FROM kniha WHERE id_kniha = 99")->fetch(); echo @$r["nazev"] ?? "(null) "; });
$zkus("LIKE v uvozovkách", function($db) { $q = $db->prepare("SELECT nazev FROM kniha WHERE nazev LIKE '%?%'"); $q->execute(["a"]); });
$q = $db->prepare("UPDATE kniha SET nazev = 'Babička' WHERE id_kniha = 3"); $q->execute(); echo "UPDATE na stejnou hodnotu, rowCount: " . $q->rowCount() . "\n";
$q = $db->prepare("SELECT nazev FROM kniha WHERE id_kniha = ?"); $q->execute(["3 OR 1=1"]); echo "text '3 OR 1=1' v parametru, řádků: " . count($q->fetchAll()) . "\n";
$zkus("prázdný text do cizího klíče", fn($db) => $db->exec("INSERT INTO kniha (nazev, cena, id_autor) VALUES ('x', 1, '')"));
echo "password_verify na MD5: " . var_export(password_verify("uziv1", md5("uziv1")), true) . "\n";
$r = $db->query("SELECT COUNT(*) AS pocet FROM kniha")->fetch(); echo "výchozí fetch, klíče: " . implode(", ", array_keys($r)) . "\n";
$q = $db->prepare("SELECT nazev FROM kniha ORDER BY ? LIMIT 2"); $q->execute(["nazev"]); echo "ORDER BY ?: " . implode(", ", $q->fetchAll(PDO::FETCH_COLUMN)) . "\n";
$db->exec("CREATE TEMPORARY TABLE zbozi (id INT, cena INT, uziv_id INT)"); $db->exec("INSERT INTO zbozi VALUES (1, 100, 1)");
$q = $db->prepare("UPDATE zbozi SET cena = ?, uziv_id = ? WHERE id = ? AND cena < ?");
$q->execute([150, 2, 1, 150]); echo "příhoz 150: " . $q->rowCount(); $q->execute([120, 3, 1, 120]); echo ", příhoz 120: " . $q->rowCount() . "\n";
$q = $db->prepare("SELECT nazev FROM kniha WHERE id_kniha = :id"); $q->execute(["id" => 3]); echo "pojmenovaný parametr: " . $q->fetchColumn() . "\n";
echo "(int)\"3abc\" = " . (int)"3abc" . ", (int)\"abc\" = " . (int)"abc" . "\n";
echo "MD5(uziv1) = " . md5("uziv1") . "\n";
