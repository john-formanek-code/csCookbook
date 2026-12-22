<?php
require_once "db_connect.php";

$naStranku = 4;
$celkem = $db->query("SELECT COUNT(*) FROM kniha")->fetchColumn();
$stran  = max(1, (int)ceil($celkem / $naStranku));
$strana = min(max(1, (int)($_GET["strana"] ?? 1)), $stran);

$query = $db->prepare("SELECT nazev FROM kniha ORDER BY id_kniha LIMIT ? OFFSET ?");
$query->bindValue(1, $naStranku, PDO::PARAM_INT);
$query->bindValue(2, ($strana - 1) * $naStranku, PDO::PARAM_INT);
$query->execute();

foreach($query as $k) {
    echo htmlspecialchars($k["nazev"]) . "<br>\n";
}
for($i = 1; $i <= $stran; $i++) {
    echo $i == $strana ? "$i " : "<a href=\"?strana=$i\">$i</a> ";
}
