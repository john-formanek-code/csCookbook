<form action="soucet.php" method="get">
  <input type="number" name="a"> + <input type="number" name="b">
  <input type="submit" value="Sečti">
</form>
<?php
if (isset($_GET["a"], $_GET["b"])) {
    if (is_numeric($_GET["a"]) && is_numeric($_GET["b"])) {
        echo "<p>Součet: " . ($_GET["a"] + $_GET["b"]) . "</p>\n";
    } else {
        echo "<p>Zadej dvě čísla.</p>\n";
    }
}
?>
