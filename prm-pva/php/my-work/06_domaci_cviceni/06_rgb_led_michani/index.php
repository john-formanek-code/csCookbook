<?php
    ob_start(); //zapnuti output bufferingu

    if(isset($_GET["reset"])) {
        //vypneme LED - smazeme cookies
        setcookie("r", "", time() - 3600);
        setcookie("g", "", time() - 3600);
        setcookie("b", "", time() - 3600);
        $r = 0;
        $g = 0;
        $b = 0;
    } else if(isset($_GET["submit"])) {
        //odeslany formular - nezaskrtnuty checkbox se vubec neposle -> isset
        $r = isset($_GET["r"]) ? 1 : 0;
        $g = isset($_GET["g"]) ? 1 : 0;
        $b = isset($_GET["b"]) ? 1 : 0;

        //ulozime do cookies na 30 dni
        setcookie("r", $r, time() + 3600 * 24 * 30);
        setcookie("g", $g, time() + 3600 * 24 * 30);
        setcookie("b", $b, time() + 3600 * 24 * 30);
    } else {
        //jen jsme otevreli stranku -> nacteme stav z cookies
        $r = isset($_COOKIE["r"]) ? $_COOKIE["r"] : 0;
        $g = isset($_COOKIE["g"]) ? $_COOKIE["g"] : 0;
        $b = isset($_COOKIE["b"]) ? $_COOKIE["b"] : 0;
    }

    //barva v hex: kazda slozka bud ff (sviti) nebo 00 (nesviti)
    $barva = "#" . ($r == 1 ? "ff" : "00") . ($g == 1 ? "ff" : "00") . ($b == 1 ? "ff" : "00");

    //nazev barvy podle smichani
    if($r == 1 && $g == 1 && $b == 1) {
        $nazev = "bila";
    } else if($r == 1 && $g == 1) {
        $nazev = "zluta";
    } else if($r == 1 && $b == 1) {
        $nazev = "fialova";
    } else if($g == 1 && $b == 1) {
        $nazev = "tyrkysova";
    } else if($r == 1) {
        $nazev = "cervena";
    } else if($g == 1) {
        $nazev = "zelena";
    } else if($b == 1) {
        $nazev = "modra";
    } else {
        $nazev = "vypnuto";
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>RGB Led - michani</title>

    <style>
        table, td {
            border: 1px solid black;
            text-align: center;
        }
        td {
            width: 80px;
            height: 80px;
        }
    </style>
</head>
<body>
    <table>
        <tr>
            <th>RGB Led</th>
        </tr>
        <tr>
            <td bgcolor="<?php echo $barva; ?>"></td>
        </tr>
    </table>

    <p>Barva: <b><?php echo $nazev; ?></b> (<?php echo $barva; ?>)</p>

    <form action="index.php" method="GET">
        <input type="checkbox" name="r" id="r" value="1" <?php echo $r == 1 ? "checked" : ""; ?> />
        <label for="r">Red</label>

        <input type="checkbox" name="g" id="g" value="1" <?php echo $g == 1 ? "checked" : ""; ?> />
        <label for="g">Green</label>

        <input type="checkbox" name="b" id="b" value="1" <?php echo $b == 1 ? "checked" : ""; ?> />
        <label for="b">Blue</label>
        <br>
        <input type="submit" name="submit" value="Nastavit"/>
        <input type="submit" name="reset" value="Vypnout"/>
    </form>
</body>
</html>
<?php
    ob_end_flush(); //vyplachnuti output bufferu
?>
