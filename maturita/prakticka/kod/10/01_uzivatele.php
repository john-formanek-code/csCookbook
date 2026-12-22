<?php
require_once "db_connect.php";
// příprava pro zkoušku ukázek: nahraje rozsireni.sql po jednotlivých příkazech
foreach(array_filter(array_map("trim", explode(";", file_get_contents("rozsireni.sql")))) as $prikaz) {
    $db->exec($prikaz);
}

$uzivatele = [
    ["admin", "tajne123", "admin"],
    ["eva", "eva1", "ctenar"],
    ["petr", "petr1", "ctenar"],
];
$query = $db->prepare("INSERT INTO uziv (uziv_login, uziv_heslo, uziv_role)
                       VALUES (?, ?, ?)");
foreach($uzivatele as [$login, $heslo, $role]) {
    $query->execute([$login, password_hash($heslo, PASSWORD_DEFAULT), $role]);
}

foreach($db->query("SELECT uziv_id, uziv_login, uziv_role, LENGTH(uziv_heslo) AS delka FROM uziv") as $u) {
    echo implode(" ", $u) . "\n";
}
