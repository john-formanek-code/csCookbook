<?php
// Ověření celého průchodu přes skutečný webový server (PDO nad zkušební databází knihovna).
$koren = is_dir("../koren") ? "../koren" : "..";
$port = 8391;
$pred = '<?php session_start(); require_once "db_connect.php"; require_once "funkce.php"; ';
file_put_contents("$koren/_tajne.php", $pred . 'vyzadujPrihlaseni(); echo "tajné: " . $_SESSION["login"];');
file_put_contents("$koren/_admin.php", $pred . 'vyzadujRoli("admin"); echo "správa";');
file_put_contents("$koren/_registrace.php", $pred . 'echo registruj($db, $_POST["login"], $_POST["heslo"]) ?: "ok";');
file_put_contents("$koren/_bez_exit.php", $pred . 'if($_POST["nazev"] == "") { header("Location: 04_vlozit.php"); }
    $db->prepare("INSERT INTO kniha (nazev, cena) VALUES (?, 0)")->execute([$_POST["nazev"]]);');
file_put_contents("$koren/_pozde.php", "<html>\n" . '<?php header("Location: 02_vypis.php");');

$cmd = [PHP_BINARY, "-d", "extension=mysqli", "-d", "extension=pdo_mysql", "-d", "display_errors=1", "-d", "html_errors=0", "-d", "output_buffering=0",
        "-d", "session.save_path=" . getcwd(), "-S", "127.0.0.1:$port", "-t", $koren];
$srv = proc_open($cmd, [1 => ["file", "/dev/null", "w"], 2 => ["file", "/dev/null", "w"]], $roury);
register_shutdown_function(fn() => proc_terminate($srv));
for($i = 0; $i < 50 && !@fsockopen("127.0.0.1", $port); $i++) usleep(100000);

$cookie = "";
function dotaz($popis, $cesta, $post = null) {
    global $port, $cookie;
    $h = ["method" => $post === null ? "GET" : "POST", "ignore_errors" => true, "follow_location" => 0,
          "header" => "Cookie: $cookie\r\nContent-Type: application/x-www-form-urlencoded"];
    if($post !== null) $h["content"] = http_build_query($post);
    $telo = file_get_contents("http://127.0.0.1:$port/$cesta", false, stream_context_create(["http" => $h]));
    $hl = http_get_last_response_headers();
    $kod = explode(" ", $hl[0])[1]; $kam = "";
    foreach($hl as $r) {
        if(preg_match('/^Location: (.*)/i', $r, $m)) $kam = " -> $m[1]";
        if(preg_match('/^Set-Cookie: (PHPSESSID=[^;]+)/i', $r, $m)) $cookie = $m[1];
    }
    echo "$popis: $kod$kam\n";
    return $telo;
}
$ma = fn($telo, $co) => print("   obsahuje [$co]: " . (str_contains($telo, $co) ? "ano" : "ne") . "\n");

dotaz("příprava", "01_uzivatele.php");
$t = dotaz("tajná stránka bez přihlášení", "_tajne.php"); $ma($t, "tajné");
$stara = $cookie;
$ma(dotaz("špatné heslo", "prihlaseni.php", ["login" => "eva", "heslo" => "x", "prihlasit" => 1]), "Neplatný login");
dotaz("správné heslo", "prihlaseni.php", ["login" => "eva", "heslo" => "eva1", "prihlasit" => 1]);
echo "   id session se změnilo: " . ($stara != $cookie ? "ano" : "ne") . "\n";
$ma(dotaz("tajná stránka po přihlášení", "_tajne.php"), "tajné: eva");
$ma(dotaz("správa s rolí ctenar", "_admin.php"), "nemáš oprávnění");
dotaz("odhlášení", "prihlaseni.php", ["odhlasit" => 1]);
dotaz("tajná stránka po odhlášení", "_tajne.php");
$ma(dotaz("registrace obsazeného loginu", "_registrace.php", ["login" => "eva", "heslo" => "1"]), "už existuje");
$ma(dotaz("registrace nového loginu", "_registrace.php", ["login" => "jana", "heslo" => "1"]), "ok");
dotaz("vložení", "04_vlozit.php", ["nazev" => "<b>Krakatit</b>", "cena" => "159,50", "pridat" => 1]);
$ma(dotaz("výpis", "02_vypis.php"), "<td>&lt;b&gt;Krakatit&lt;/b&gt;</td><td>neznámý</td><td>159.50</td>");
dotaz("úprava", "05_upravit.php", ["id_kniha" => 7, "nazev" => "Krakatit", "id_autor" => 1, "ulozit" => 1]);
$ma(dotaz("výpis", "02_vypis.php"), "<td>Krakatit</td><td>Čapek</td><td>159.50</td>");
dotaz("smazání", "06_smazat.php", ["id_kniha" => 7, "smazat" => 1]);
$ma(dotaz("výpis", "02_vypis.php"), "Krakatit");
$ma(dotaz("úprava neexistující knihy", "05_upravit.php?id=999"), "neexistuje");
dotaz("prázdný název, přesměrování bez exit", "_bez_exit.php", ["nazev" => ""]);
$ma(dotaz("výpis", "02_vypis.php"), "<tr><td></td><td>neznámý</td><td>0.00</td></tr>");
$t = dotaz("hlavička po výpisu", "_pozde.php");
$ma($t, "Cannot modify header information - headers already sent by (output started at");
