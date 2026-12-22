<?php
require_once "db_connect.php";

$chyba = "";
$nazev = trim($_POST["nazev"] ?? "");
$cena  = str_replace(",", ".", trim($_POST["cena"] ?? ""));

if(isset($_POST["pridat"])) {
    if($nazev == "") {
        $chyba = "Vyplň název.";
    } else if(!is_numeric($cena) || $cena < 0) {
        $chyba = "Cena musí být nezáporné číslo.";
    } else {
        $query = $db->prepare("INSERT INTO kniha (nazev, cena) VALUES (?, ?)");
        $query->execute([$nazev, $cena]);
        header("Location: 02_vypis.php");
        exit;
    }
}
?>
<form action="" method="post">
    <p class="chyba"><?= $chyba ?></p>
    Název: <input type="text" name="nazev" value="<?= htmlspecialchars($nazev) ?>">
    Cena: <input type="text" name="cena" value="<?= htmlspecialchars($cena) ?>">
    <input type="submit" name="pridat" value="Přidat">
</form>
