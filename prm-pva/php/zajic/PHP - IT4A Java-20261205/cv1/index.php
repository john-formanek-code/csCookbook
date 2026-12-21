<html>
    <head>

    </head>
    <body>
        Hello world!
        <br>
        <?php
            function radek() {
                echo "<br>";
            }

            function vypisCisla($a, $b) {
                
                for($i = $a; $i <= $b; $i++) {
                    echo $i . "<br>";
                }
            }

            echo "nugneH !";
            radek();

            $variable = "Ahoj svete!";
            echo $variable . "<br>";
            var_dump($variable);
            radek();
            $pole = array(1, 2.1, 3, "ctyri");
            var_dump($pole);
            radek();

            for($i = 0; $i < count($pole); $i++) {
                echo $pole[$i] . " ";
            }

            radek();

            $pole_asc = array(
                "prvni" => "kafe",
                "druhy" => "caj"
            );
            var_dump($pole_asc);
            radek();

            echo $pole_asc["druhy"];
            radek();

            unset($pole_asc["prvni"]);
            var_dump($pole_asc);

            radek();
            vypisCisla(10, 5);
        ?> 
    </body>
</html>