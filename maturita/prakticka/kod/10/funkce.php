<?php
function prihlas($db, $login, $heslo) {
    $query = $db->prepare("SELECT * FROM uziv WHERE uziv_login = ?");
    $query->execute([$login]);
    $uziv = $query->fetch();

    if($uziv === false || !password_verify($heslo, $uziv["uziv_heslo"])) {
        return false;
    }
    session_regenerate_id(true);
    $_SESSION["uziv_id"] = $uziv["uziv_id"];
    $_SESSION["login"]   = $uziv["uziv_login"];
    $_SESSION["role"]    = $uziv["uziv_role"];
    return true;
}

function jePrihlasen() {
    return isset($_SESSION["uziv_id"]);
}

function vyzadujPrihlaseni() {
    if(!jePrihlasen()) {
        header("Location: prihlaseni.php");
        exit;
    }
}

function vyzadujRoli($role) {
    vyzadujPrihlaseni();
    if($_SESSION["role"] != $role) {
        http_response_code(403);
        die("Na tohle nemáš oprávnění.");
    }
}

function registruj($db, $login, $heslo) {
    try {
        $query = $db->prepare("INSERT INTO uziv (uziv_login, uziv_heslo)
                               VALUES (?, ?)");
        $query->execute([$login, password_hash($heslo, PASSWORD_DEFAULT)]);
        return "";
    } catch(PDOException $e) {
        if($e->errorInfo[1] == 1062) {
            return "Tento login už existuje.";
        }
        throw $e;
    }
}
