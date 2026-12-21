<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pong</title>
</head>

<body>
    <h1>Calculator</h1>
    <form action="" method="get">
        <input type="number" name="num1" placeholder="Zadej cislo" required/>
        <select name="operation">
            <option value="+">+</option>
            <option value="-">-</option>
            <option value="*">*</option>
            <option value="/">/</option>
        </select>
        <input type="number" name="num2" placeholder="Zadej cislo" required/>
        <input type="submit" name="submit" value="Send">
    </form>

    <?php
        if(isset($_GET["num1"]) && isset($_GET["num2"]) && isset($_GET["operation"])) {
            $op = htmlspecialchars($_GET["operation"]);
            $num1 = htmlspecialchars($_GET["num1"]);
            $num2 = htmlspecialchars($_GET["num2"]);

            switch($op) {
                case "+":
                    //kod
                    echo "Soucet " . $num1 . " a " . $num2 . "je :" . ($num1 + $num2); 
                    break;

                case "-":
                    //kod
                    echo "Rozdíl " . $num1 . " a " . $num2 . "je :" . ($num1 - $num2); 
                    break;    

                case "*":
                    //kod
                    echo "Násobek " . $num1 . " a " . $num2 . "je :" . ($num1 * $num2); 
                    break;

                case "/":
                    //kod
                    echo "Podíl " . $num1 . " a " . $num2 . "je :" . ($num1 / $num2); 
                    break;
                default:
                    break;
            }
        } else {
            //neni zadany vstup
        }
    ?>
</body>
</html>