<?php
file_put_contents("zprava.txt", "první\n");                 // přepíše soubor
file_put_contents("zprava.txt", "druhá\n", FILE_APPEND);    // připíše
echo file_get_contents("zprava.txt");                       // celý obsah jako text
$radky = file("zprava.txt", FILE_IGNORE_NEW_LINES);         // pole řádků
echo "řádků: ", count($radky), "\n";
