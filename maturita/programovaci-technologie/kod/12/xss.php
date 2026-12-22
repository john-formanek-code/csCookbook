<?php
$vzkaz = "<script>alert('ahoj')</script>";      // tohle někdo napsal do komentáře
echo "<p>" . $vzkaz . "</p>\n";
echo "<p>" . htmlspecialchars($vzkaz) . "</p>\n";
?>
