<?php
$jmeno = '<b>Eva</b> "4.A"';
echo "<p>" . $jmeno . "</p>\n";
echo "<p>" . htmlspecialchars($jmeno) . "</p>\n";
echo '<input name="jmeno" value="' . htmlspecialchars($jmeno) . "\">\n";
?>
