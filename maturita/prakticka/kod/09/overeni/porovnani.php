<?php
var_dump("5" == 5);          // po převodu typů stejné
var_dump("5" === 5);         // text není celé číslo
var_dump("10" == "1e1");     // oba texty vypadají jako číslo
var_dump("10" === "1e1");
var_dump(0 == "ahoj");       // PHP 8 porovná jako texty
var_dump("0" == false);
?>
