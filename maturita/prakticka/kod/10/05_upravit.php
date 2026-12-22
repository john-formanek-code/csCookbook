<?php
require_once "db_connect.php";

// 1) formulář byl odeslán: ulož a přesměruj
if(isset($_POST["ulozit"])) {
    $query = $db->prepare("UPDATE kniha SET nazev = ?, id_autor = ?
                           WHERE id_kniha = ?");
    $autor = $_POST["id_autor"] ?: null;
    $query->execute([trim($_POST["nazev"]), $autor, (int)$_POST["id_kniha"]]);
    header("Location: 02_vypis.php");
    exit;
}

// 2) přišel odkaz s id: načti upravovaný záznam a seznam autorů
$query = $db->prepare("SELECT id_kniha, nazev, id_autor FROM kniha WHERE id_kniha = ?");
$query->execute([(int)($_GET["id"] ?? 0)]);
$kniha = $query->fetch();
if($kniha === false) {
    die("Taková kniha neexistuje.");
}
$query = $db->query("SELECT id_autor, prijmeni FROM autor ORDER BY prijmeni");
$autori = $query->fetchAll();
?>
<form action="" method="post">
    <input type="hidden" name="id_kniha" value="<?= $kniha["id_kniha"] ?>">
    Název: <input type="text" name="nazev"
                  value="<?= htmlspecialchars($kniha["nazev"]) ?>">
    Autor: <select name="id_autor">
        <option value="">neznámý</option>
<?php
foreach($autori as $a) {
    $vybrany = ($a["id_autor"] == $kniha["id_autor"]) ? " selected" : "";
    $jmeno = htmlspecialchars($a["prijmeni"]);
    echo "        <option value=\"{$a["id_autor"]}\"$vybrany>$jmeno</option>\n";
}
?>
    </select>
    <input type="submit" name="ulozit" value="Uložit">
</form>
