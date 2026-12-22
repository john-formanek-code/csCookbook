<?php
$pocet = isset($_POST["pocet"]) ? (int)$_POST["pocet"] + 1 : 1;
echo "<p>Zobrazeno: $pocet</p>\n";
?>
<form action="pocet_skryte.php" method="post">
  <input type="hidden" name="pocet" value="<?php echo $pocet; ?>">
  <input type="submit" value="Znovu">
</form>
