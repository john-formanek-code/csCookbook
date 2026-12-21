<?php
    ob_start();

    //nactu barvu z http requestu
    if(isset($_GET["color"])) {
        $color = $_GET["color"];
    }

    //je nastavena cookie color ?
    if(isset($_COOKIE["color"])) {
        //mame barvu v cookie -> obarvime ji tabulku
        if(isset($color)) {
            setcookie("color", $color, time() + 3600);
        } else {
            $color = $_COOKIE["color"];
        }
    } else {
        //nemame barvu v cookie -> vytvorime + obarvime tabulku
        setcookie("color", $color, time() + 3600);
    }
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>

    <style>
        table, td {
            border: 1px solid black;
            text-align: center;
        }
    </style>
</head>
<body>
    <table>
        <tr>
            <th>RGB Led</th>
        </tr>
        <tr>
            <td bgcolor="<?php echo $_COOKIE["color"] ?>">X</td>
        </tr>
    </table>
    
    <form action="" method="GET">
        <label for="white">Off</label>
        <input type="radio" name="color" id="white" value="white" />

        <label for="red">Red</label>
        <input type="radio" name="color" id="red" value="red" />

        <label for="green">Green</label>
        <input type="radio" name="color" id="green" value="green" />
        
        <label for="blue">Blue</label>
        <input type="radio" name="color" id="blue" value="blue" />
        <br>
        <input type="submit" name="submit" value="submit"/>
    </form>

</body>
</html>
<?php
    ob_end_flush();
?>