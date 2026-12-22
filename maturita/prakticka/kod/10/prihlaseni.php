<?php
session_start();
require_once "db_connect.php";
require_once "funkce.php";

$chyba = "";
if(isset($_POST["odhlasit"])) {
    session_unset();
    session_destroy();
    header("Location: prihlaseni.php");
    exit;
}
if(isset($_POST["prihlasit"])) {
    if(prihlas($db, trim($_POST["login"]), $_POST["heslo"])) {
        header("Location: prihlaseni.php");
        exit;
    }
    $chyba = "Neplatný login nebo heslo.";
}
?>
<?php if(jePrihlasen()): ?>
    Přihlášen: <?= htmlspecialchars($_SESSION["login"]) ?>

    <form action="" method="post">
        <input type="submit" name="odhlasit" value="Odhlásit">
    </form>
<?php else: ?>
    <form action="" method="post">
        login: <input type="text" name="login">
        heslo: <input type="password" name="heslo">
        <input type="submit" name="prihlasit" value="Přihlásit"> <?= $chyba ?>

    </form>
<?php endif; ?>
