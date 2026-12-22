<?php
require_once "db_connect.php";

if(isset($_POST["smazat"])) {
    try {
        $query = $db->prepare("DELETE FROM kniha WHERE id_kniha = ?");
        $query->execute([(int)$_POST["id_kniha"]]);
        header("Location: 02_vypis.php");
        exit;
    } catch(PDOException $e) {
        if($e->errorInfo[1] != 1451) {
            throw $e;
        }
        echo "Knihu nejde smazat, jsou na ni navázané výpůjčky.";
    }
}
