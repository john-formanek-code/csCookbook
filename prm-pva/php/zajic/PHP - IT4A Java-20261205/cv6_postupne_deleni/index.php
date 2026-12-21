<?php
    ob_start(); // zapnuti vystupniho bufferovani
?>
<html>
    <head>

    </head>
    <body>
        <form method="POST" action="index.php"> 
            <input type="number" id="number1" name="number1" required placeholder="Cislo M"></input>
            <input type="number" id="number2" name="number2" required placeholder="Cislo N"></input>
            <input type="number" id="number3" name="number3" required placeholder="Pocet des. mist"></input>

            <br>
            <input type="submit"></input>
        </form>

        <form method="GET" action="index.php">            
            <input type="submit" name="reset" value="RESET"></input>
        </form>


        <?php
            if(isset($_GET["reset"])) {
                //reset cookies
                unset($_COOKIE["M"]);
                unset($_COOKIE["N"]);
                unset($_COOKIE["COUNT"]);
            }

            //manipulace s COOKIES - nacteni predchoziho vysledku
            if(isset($_COOKIE["M"])) {
                //uz jsme ulozili cookies
                echo "M:" . $_COOKIE["M"] . "<br>";
                echo "N:" . $_COOKIE["N"] . "<br>";
                echo "COUNT:" . $_COOKIE["COUNT"] . "<br>";
            }

            //nacti data do php promennych
            if(isset($_POST["number1"])) {
                $M = $_POST["number1"];
                $N = $_POST["number2"];
                $COUNT = $_POST["number3"];

                //zapsani do cookies
                setcookie("M", $M);
                setcookie("N", $N);
                setcookie("COUNT", $COUNT);



                if($N != 0) {
                    //budeme delat vypocet
                    $result = (int)($M / $N);
                    $reminder = $M % $N;

                    $M = $reminder * 10;
                    echo "result: " . $result . ",<br>";

                    for($i = 0; $i < $COUNT; $i++) {
                        $result = (int)($M / $N);
                        $reminder = $M % $N;

                        $M = $reminder * 10;
                        echo $result;

                        if((($i + 1) % 10) == 0) {
                           echo "<br>";
                        }
                    }
                }
            }
            
        ?>
    </body>
</html>
<?php
    ob_end_flush();
?>