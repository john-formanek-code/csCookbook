<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Document</title>
    </head>
    <body>
        <form action="" method="get">
            <input type="text" placeholder="test" minlength="3" maxlength="15" required><br>
            <select name="SelectTest">
                <option value="a">AAAA</option>
                <option value="b">BBBB</option>
                <option value="c">CCCC</option>
            </select>
            <br>
            <fieldset>
                <legend>Fieldset 1</legend>
                <input type="radio" id="r1a" value="r1a" name="group1" checked><label for="r1a">Radio1</label>
                <input type="radio" id="r1b" value="r1b" name="group1"><label for="r1b">Radio2</label>
                <br>
                <input type="radio" id="r2a" value="r2a" name="group2"><label for="r2a">Radio1b</label>
                <input type="radio" id="r2b" value="r2b" name="group2"><label for="r2b">Radio2b</label>
                <br>
                <input type="checkbox" id="ch1" name="ch1" value="ch1"><label for="ch1">Check 1</label>
                <input type="checkbox" id="ch2" name="ch2" value="ch2"><label for="ch2">Check 2</label>
            </fieldset>
            <br>
            <input type="submit" value="Send From">
            <input type="reset" value="Reset From">
        </form>
    </body>
</html>