<html>
    <head>

    </head>
    <body>
        <?php
            require_once "prvni.php";
            require_once "prvni.php";
        ?>

        <form action="index.php" method="GET">
            <input type="number" id="number" name="a">
            <input type="number" id="number" name="b">
            <input type="number" id="number" name="c">
            
            <input type="submit">
        </form>
        <?php
            //generovani tabulky
            $side_A = $_GET["a"];
            $side_B = $_GET["b"];
            $side_C = $_GET["c"];

            echo $side_A . " " . $side_B . " " . $side_C . "<br>";

            $nejvetsi = 0;
            $menis1 = 0;
            $menis2 = 0;

            if($side_A > $side_B) {
                // a > b  ?c
                if($side_A > $side_C) {
                    $nejvetsi = $side_A;
                    $menis1 = $side_B;
                    $menis2 = $side_C;
                } else {
                    $nejvetsi = $side_C;
                    $menis1 = $side_B;
                    $menis2 = $side_A;
                }
            } else {
                // b > a  ?c
                if($side_B > $side_C) {
                    $nejvetsi = $side_B;
                    $menis1 = $side_A;
                    $menis2 = $side_C;
                } else {
                    $nejvetsi = $side_C;
                    $menis1 = $side_B;
                    $menis2 = $side_A;
                }
            }

            //dve kratsi strany > dlouha strana
            if($nejvetsi < ($menis1 + $menis2)) {
                echo "Jedna se o trojuhelnik <br>";
                $c2 = $nejvetsi * $nejvetsi;
                $a2b2 = ($menis1 * $menis1) + ($menis2 * $menis2);

                if($c2 > $a2b2) {
                    echo "Tupouhly trojuhelnik <br>";
                } else if($c2 == $a2b2) {
                    echo "Pravouhly trojuhelnik <br>";
                } else {
                    echo "Ostry trojuhelnik <br>";
                }
            }
            else
            {
                echo "Nejedna se o trojuhelnik <br>";
            }



        ?>
    </body>
</html>