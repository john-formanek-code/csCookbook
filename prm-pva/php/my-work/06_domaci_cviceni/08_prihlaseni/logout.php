<?php
    ob_start(); //zapnuti output bufferingu (kvuli header)
    session_start(); //musime ji spustit, abychom ji mohli zrusit

    session_unset(); //smaze vsechny promenne v session
    session_destroy(); //zrusi celou session

    header("Location: login.php");
    exit;
?>
