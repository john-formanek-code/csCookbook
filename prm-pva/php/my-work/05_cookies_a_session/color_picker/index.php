<?php
    const MAX_COLORS = 5;
    const COOKIE_NAME = "COLORS";

    // cookie je ve tvaru "255,0,0;0,255,0" -> pole poli [r, g, b]
    function loadColors() {
        $colors = array();
        $raw = isset($_COOKIE[COOKIE_NAME]) ? $_COOKIE[COOKIE_NAME] : "";
        foreach(explode(";", $raw) as $item) {
            $parts = explode(",", $item);
            if(count($parts) == 3) {
                $colors[] = array((int)$parts[0], (int)$parts[1], (int)$parts[2]);
            }
        }
        return array_slice($colors, 0, MAX_COLORS);
    }

    function saveColors($colors) {
        $items = array();
        foreach($colors as $c) {
            $items[] = implode(",", $c);
        }
        setcookie(COOKIE_NAME, implode(";", $items), time() + 60 * 60 * 24 * 30);
    }

    $colors = loadColors();

    if(isset($_GET["reset"])) {
        setcookie(COOKIE_NAME, "", time() - 3600);
        header("Location: index.php");
        exit;
    }

    // barva z URL, jinak bila
    $r = isset($_GET["r"]) ? (int)$_GET["r"] : 255;
    $g = isset($_GET["g"]) ? (int)$_GET["g"] : 255;
    $b = isset($_GET["b"]) ? (int)$_GET["b"] : 255;

    // ulozeni do cookie - jen kdyz je v URL cela barva
    if(isset($_GET["r"], $_GET["g"], $_GET["b"])) {
        $new = array($r, $g, $b);

        // stejna barva uz v seznamu je -> odstranime, aby nebyla dvakrat
        $colors = array_values(array_filter($colors, function($c) use ($new) {
            return $c != $new;
        }));

        // nejnovejsi nahoru, drzime max 5
        array_unshift($colors, $new);
        $colors = array_slice($colors, 0, MAX_COLORS);

        saveColors($colors);
    }

    $hex = sprintf("#%02x%02x%02x", $r, $g, $b);
?>

<!DOCTYPE html>
<html lang="cs">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Color picker</title>
</head>
<body>
    <h2>Color picker</h2>

    <div style="width: 200px; height: 100px; border: 1px solid black; background-color: <?= $hex ?>"></div>
    <p>RGB(<?= $r ?>, <?= $g ?>, <?= $b ?>) &ndash; <?= $hex ?></p>

    <form method="GET" action="index.php">
        <label for="r">R</label>
        <input type="number" id="r" name="r" min="0" max="255" required value="<?= $r ?>"><br>
        <label for="g">G</label>
        <input type="number" id="g" name="g" min="0" max="255" required value="<?= $g ?>"><br>
        <label for="b">B</label>
        <input type="number" id="b" name="b" min="0" max="255" required value="<?= $b ?>"><br><br>

        <input type="submit" value="Zobrazit a ulozit">
        <input type="submit" name="reset" value="Reset">
    </form>

    <h3>Posledni barvy (max <?= MAX_COLORS ?>)</h3>
    <?php if(count($colors) == 0): ?>
        <p>Zatim zadna.</p>
    <?php else: ?>
        <div>
            <?php foreach($colors as $c): ?>
                <a href="index.php?r=<?= $c[0] ?>&g=<?= $c[1] ?>&b=<?= $c[2] ?>"
                   style="display: inline-block; width: 50px; height: 50px; border: 1px solid black; background-color: rgb(<?= implode(",", $c) ?>)"
                   title="RGB(<?= implode(", ", $c) ?>)"></a>
            <?php endforeach; ?>
        </div>
    <?php endif; ?>
</body>
</html>
