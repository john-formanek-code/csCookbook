/* tøída realizující zlomky a operace s nimi */
/* pomùcka pro html tagy: <></>  <P></P> */

package sps;

/** 
 * <P>Tøída SPSFractionLong realizuje podmnožinu matematcké množiny
 * racionálních èísel (tedy zlomkù) a nejbìžnìjší operace s nimi.
 * Tato trida volne navazuje na tridu Zlomek.java,
 * ale dava si za cil byt propracovanejsi a vyuzivat
 * jazyk Java dusledneji a take byt dobrym prikladem
 * jak tridy psat :-)</P>
 * 
 * <P>Soubor SPSFractionLong.java obsahuje dva druhy komentaru:
 * <UL>
 * <LI>javadoc dokumentace pro vygenerovani "uzivatelske" dokumentace
 * systemem javadoc, který bude obsahovat odkazy na komentáøe 
 * programátorské,</LI>
 * <LI>klasicke C-like komentaøe, ve kterych 
 * bude programatorska dokumentace (co a jak bylo napsano)</LI>
 * </UL>
 * </P>
 *
 * <P>Snahou autora je pøipravit maximálnì pøehlednou a dokumentovanou 
 * tøídu, ve které èetnáø najde inspiraci pro vlastní práci a programování.
 * Prostžedkem pro tento cíl je dobré dokumentování zdrojového textu tøídy.
 * </P>
 * 
 * <P>Pozn: Všechny komntáøe jsou psány èesky, všechny identifikátory jsou
 * pojmenovány anglicky.</P>
 * 
 * <H3>Popis tøídy</H3>
 * <P>Zlomek je ve tøídì realizován pomocí dojice èísel typu long, tedy pomocí jmenovatele a 
 * èitatele. Všechny výpoèty probíhají v rámci datového typu long se všemi výhodami a
 * omezenímy. Konstruktor (je v podstatì jeden, všechny ostatní jej pøetìžují) pøevezme èíslo 
 * pro èitatel, pro jmenovatel a zlomek zkrátí! (za použití Eukledova algoritmu).
 * Dále nastaví znaménko zlomku ke èitateli (z toho plyne, že jmenovatel je vždy kladné celé èíslo
 * a èitatel mùže být i záporný i nula).</P>
 * 
 * <P>Po zkrácení jsou naplnìny instanèní finální promìnné (konstanty). Nový objekt 
 * má konstantní povahu a jeho hodnoty nelze mìnit. Pokud zlomek uý ve výpoètech nebude potøeba,
 * pøedá se celý objekt ke zrušení. Jednou vytvoøený objekt je pevnì daný a jen programátor
 * rozhoduje zda jej bude ještì potøebovat nebo ne (obdeobnì funguje tøída String). U vìtšiny operací
 * to nevadí, ale napø. u pøevrácené hodnoty by se mohlo zdát, že vytvoøení nového
 * objektu je zbyzeèné...
 * </P>
 * 
 * <P>Tøída je koncipována jako final, není možné tedy od ní odvodit podtøídu.
 * To je rozumné ze dvou dùvodù:<OL>
 * <LI>z matematického hlediska nemá smysl vytváøet nìjaký superzlomek se tøemi a více promìnnými</LI>
 * <LI>z pohledu jazyky java mùže kompilátor kód tøídy lépe optimalizovat, protože ví, že se od ní
 * nebude dìdit.</LI>
 * </OL></P>
 * 
 * <P>Tøída sama je podtøídou tøídy {@link java.lang.Number} 
 * z balíku {@code java.lang}. Abstraktní tøída
 * Number definuje spoleèné metody všem èíselným tipùm, proto je vhodné, abychom
 * je implementovali také.</P>
 * 
 * Pozor! Datový tip long má rozsah -(2^63)..(2^63)-1, tedy je omezenou podmonožinu celých èísel.
 * To s sebou pøináší jistá omezení pro aritmetické operace. Napø. Souèet následujících 
 * dvou zlomkù nelze provést: (191/113867580270796560)+(1097/8838970918520582970), protože
 * jejich nejmenší spoleèný násobek je mimo rozsah typu long. Avšak výsledek je:
 * 6361/3721671965692877040, kde èitatel i jmenovatel v rozsahu typu long jsou!!! Proè?
 * Tuto otázku ponechám ètenáøi k promyšlení :-)
 * 
 * @author Ladislav Kasparek
 * @version 0.8
 * @see <a href="http://docs.oracle.com/javase/1.5.0/docs/api/java/lang/Number.html">
 * java.lang.Number</a>
 * 
 */

public final class SPSFractionLong extends Number {

  /* **** blok promìnných a konstant **** */
  /**
   * Jmenovatel zlomku. Promenna je privatni konstantou typu long. 
   * Konstruktor ji jednou pro vzdy nastavi a uz jineni mozne menit.
   * pro jeji cteni je mozne pouzit metodu {@link #getDenominator()}.
   */ 
  private final long DENOMINATOR;
  
  /**
   * Èitatel zlomku. Promenna je privatni konstantou typu long. 
   * Konstruktor ji jednou pro vzdy nastavi a uz jineni mozne menit.
   * pro jeji cteni je mozne pouzit metodu {@link #getNumerator()}.
   */ 
  private final long NUMERATOR;

  /*******************************/
  /* **** blok konstruktorù **** */


  /**
   * Primární konstruktor pro všechny instance této tøídy. Všechny ostatní konstruktory
   * jej pøetìžují a ve svém tìle po úpravì svých parametrù jej volají. Tento konstruktor
   * pøeète dvì lon èísla (èitatel a jmenovatel), zlomek zkrátí (pomocí Eukleidova algoritmu)
   * a upraví znaménko zlomku, tak aby jej nesl èitatel.
   * <PRE>
   * new SPSFractionLong(1,3).toString() -> "1/3" -- OK
   * new SPSFractionLong(-1,3).toString() -> "-1/3" -- OK
   * new SPSFractionLong(1,-3).toString() -> "-1/3" -- OK
   * new SPSFractionLong(-24,-8).toString() -> "3/1" -- OK, zkráceno
   * new SPSFractionLong(25,0).toString() -> chyba!!
   * new SPSFractionLong(25,100).toString() -> "1/4" -- OK, zkráceno
   * new SPSFractionLong(2 222 222 222,1).toString() -> není long
   * new SPSFractionLong(2 222 222 222L,1,).toString() -> "2222222222/1" -- OK
   * </PRE>
   * 
   * @throws IllegalArgumentException Pokud je zadan jmenovatel rovny 0 
   * @param num Jmenovatel zlomku. Vstupní parametr je typu long. 
   * @param den Èitatel zlomu.  Vstupní parametr je typu long. 
   * @see <a href="http://en.wikipedia.org/wiki/Euclidean_algorithm">Eukleiduv
   * alg. na Wikipedia.org</a>
   */
  public SPSFractionLong(long num, long den) throws IllegalArgumentException {
    /* je-li jmenovatel 0 vyhoï výjimku */
    if (den == 0) throw new IllegalArgumentException("Nulovy jmenovatel!");
    /* vypoèti znaménko celého zlomku */
    byte sgn = (byte)(Long.signum(num) * Long.signum(den));
  
    /* pro zkraceni zlomku musime najit kladnz NSD(num, den),
     * pouzijeme eukleiduv algoritmus, který probìhne nad kladnými
     * èísly (znaménko bude jmenovateli zlomku navrácena pøi krácení).
     */
    long u = Math.abs(num), v = Math.abs(den), r;
    while (v != 0) {
      r = u % v;
      u = v;
      v = r;
    }
    /* u obsahuje NSD */
    
    /* koneèné pøiøazení hodnot obìma konstantám */
    NUMERATOR = sgn * (Math.abs(num/u));
    DENOMINATOR = Math.abs(den/u);
  }

  /**
   * Konstruktor bez parametrù. Kontruktory bez parametrù zpravidla nastavují objekty 
   * na "minimální" nebo "defaultní" hodnoty. V našem pøípadì to bude 0/1, tedy èíslo
   * nula. Volán bude {@link #SPSFractionLong(long num, long den) this(0,1)}.
   */
  public SPSFractionLong() {
    this(0,1);
  }
  
   /**
   * Konstruktor s jedním parametrem. Zadán 
   * bude jen èitatel zlomku, jmenovatel bude 1.
   * Volán bude {@link #SPSFractionLong(long num, long den) this(a,1)}.
   * @param a Èitatel zlomku.
   */
  public SPSFractionLong(long a) {
    this(a,1);
  }

  /**
   * Konstruktor, který vytvoøí zlomek z peridického èísla. Platí matematické tvrzení:
   * každý zlomek je periodickým desetinným èíslem a naopak. Tento konstruktor vytvoøí 
   * zlomek ze zadání periodického èísla. První parametr je celá èást periodického èísla,
   * druhý je neperiodická èást za desetinnou èárkou a tørtí je perioda. Napø:
   * <PRE>
   * Perioda je naznaèena v závorce
   * 0,(3)... --> new SPSFractionLong("0", "", "3").tostring() --> 1/3
   * -0,(3)... --> new SPSFractionLong("-", "", "3").tostring() --> -1/3
   * 0,(3)... --> new SPSFractionLong("", "", "3").tostring() --> 1/3
   * 0.01(24)... --> new SPSFractionLong("0", "01", "24").tostring() --> 41/3300
   * 3,(142857)... --> new SPSFractionLong("3", "", "142857").tostring() --> 22/7
   * -6,057(123)... --> new SPSFractionLong("-6", "057", "123").tostring() --> -1008511/166500 
   * </PRE>
   * Všechny tøi parametry musí být typu String, protože:
   * <UL>
   * <LI>první slouží k zadání celé èásti desetinného èísla (tedy èísla vlevo od desetinné èárky).
   * Pøedávat se musí i matematicky nesmyslný údaj "-0" nebo jen "-" pro zlomky v intervalu (-1,0).
   * <LI>druhý parametr mùže zaèínat èíslem 0, které má svùj význym ve výsledném zlomku (v promìnné
   * typu int by byl ignorován).
   * <LI>tøetí parametr mùže zaèínat èíslem 0, které má svùj význym ve výsledném zlomku (v promìnné
   * typu int by byl ignorován).
   * </UL>
   * Pøíklad korektního zápisu:
   * <PRE>
   * -0,007(002)... --> new SPSFractionLong("-0", "007", "002").tostring() --> -1399/1798200
   * </PRE>
   * 
   * @param i
   * @param np
   * @param p
   *
  */
  public SPSFractionLong(String i, String np, String p) throws IllegalArgumentException {
    this(1,3);
  }
  
  
  
  /************************************************/
  /* **** blok metod typu get (set zde není) **** */

  /**
   * Metoda "get" pro získání hodnoty jmenovatele. Tato metoda zpøístupòuje privátní
   * konstantu {@link #DENOMINATOR}, která pøedstavuje jmenovatel zlomku. Èíslo mùže být
   * jen kladné. Tato metoda je vždy používána pro pøístup k èitateli i 
   * v rámci dané tøídy (její modifikace se tedy projeví na všech místech použití,
   * což je žádoucí).
   * @return Metoda vrací long èíslo s èitatelem zlomku.
   */
  public long getDenominator() {
    return this.DENOMINATOR;
  }
  
  /**
   * Metoda "get" pro získání hodnoty èitatele. Tato metoda zpøístupòuje privátní
   * konstantu {@link #NUMERATOR}, která pøedstavuje èitatel zlomku. Èíslo mùže být
   * kladné, záporné i nula. Tato metoda je vždy používána pro pøístup k èitateli i 
   * v rámci dané tøídy (její modifikace se tedy projeví na všech místech použití,
   * což je žádoucí).
   * @return Metoda vrací long èíslo s èitatelem zlomku.
   */
  public long getNumerator() {
    return this.NUMERATOR;
  }
  
  

  /* **** blok metod pøekrytých (popø. pøetížených) z nadtøíd (java.lang.Object) **** */
  /**
   * Metoda vypíše zlomek ve zkráceném tvaru. Každá tøída má metodu {@code toSttring()}. Pokud ji 
   * nemá explicitnì definovanou, pak ji zdìdí. Zde se nabízí výps v podobì zlomku.
   * @return Metoda vypíše øetìzec ve tvaru èitatel/jmenovatel (NUMERATOR/DENOMINATOR).
   */
  @Override
  public String toString() {
    return String.format("%d/%d", getNumerator(), getDenominator());
  }

  /** Metoda vypíše zlomek jako desetinné èíslo na zadaný poèet desetinných míst. Jsou možné 
    * zvì varianty výstupu:
    * <UL>
    * <LI> je-li parametr kladný (nebo nula) udává poèet desetinných míst, na které bude zlomek
    * vypsán. Napø: 22/7 na 50 míst: 3.1428571428571428571428571428571428571428571428571
    * new SPSFractionLong(412,495).toString(50)
    * <LI>záporný parametr vypíše èíslo s periodou v závorce (pokud ji bude nožné v rámci
    * našeho jednoduchého algoritmu a v rámci typu long najít!), napø:
    * 412/495 -> 0.8(32)...
    * -1/3 -> -0.(3)...
    * 1/197 --> 0.(---)...
    * </UL>
    * 
    * Zlomek 1/197 má periodu délky 98!!
    * 1/197 --> 0.(00507614213197969543147208121827411167512690355329949238578680203045685279187817258883248730964467)...
    * to ovšem náš program nebude schopen rozpoznat :-( Ale napø. zlomek 1/219 má periodu
    * délky 8, tedy 0.(00456621)... a to náš program nalezne.
    * 
    * @param n n>=0 poèet desetinných míst, n<0 výpis s periodou, pokud jej lze "snadno najít".
    * 
    * @return Øetìzec s výspupem.
    */
  public String toString(int n) {
    long a = Math.abs(getNumerator());
    /* je zde vyøešen problém záporné nuly!!! */
    StringBuffer tmp = new StringBuffer(Math.abs(n)+21)
      .append(((getNumerator()<0)?"-":""))
      .append(a/getDenominator())
      .append(".");
    
    if (n>=0) {
      long b;
      /* je zde použit klasický algoritmus pro písemné dìlení */
        a = (a%getDenominator())*10;
        for (int i=1;i<=n;i++) {
          b=a/getDenominator();
          tmp.append(b);
          a=(a%getDenominator())*10;
        }
        return tmp.toString();
    }
    else {
    /* matematický dùkaz správnosti tohoto postupu pøesahuje rozzsah a zamìøení textu,
     * proto jej ponecháme ètenáøi (lze to zvládnout se støedoškolskou matematikou :-)
     
     vlastní algoritmus jistì lze v moha smìrech optimalizovat, to opìt pøesahuje rozsah 
     tohoto textu, tak jej ponecháme v nejjednodušší podobì ke studiu ètenáøem :-) 
     */
      boolean nalezeno = false;
      long cislo;
      prerus:
      for (int i=1; i<=18; i++) {
        for (int j=0; j<i; j++) {
          cislo = 9;
          for (int k=0; k<j; k++) cislo = cislo *10 + 9;
          for (int k=j; k<i-1; k++) cislo = cislo *10;
          if ( (cislo % getDenominator()) == 0) {
            System.out.println(cislo);
            nalezeno = true;
            break prerus;
          }
        }
      
      
      }
      if (nalezeno) {
        
      return String.format("%s mmm %d",tmp, cislo);
      }
      else return String.format("%s(---)...",tmp);
    }
    
    
  }

  /* **** blok metod "nucenì" zdìdìných (popø. pøetížených) ze tøídy java.lang.Number **** */

 /**
   * Medota celoèíselnì vydìlí èitatel jmenovatelem. Výsledek pøetypuje na long
   * (zde mùže dojít k zaokrouhlovacím chybám!)
   * Preferovaný zpùsob výpoètu, kvùli rozsahu typu long je ménì náchylný k
   * chybám pøi dìlení (avšak ke zrátì pøesnosti dochází kvùli odøíznutí
   * desetinné èásti zlomku!).
   * 
   * @return Vrací podíl èitatel/jmonovatel pøetypovaný na long.
   */
  @Override
  public long longValue() {
    return (long) (getNumerator()/getDenominator());
  }


  /**
   * Medota celoèíselnì vydìlí èitatel jmenovatelem.  Výsledek pøetypuje na int
   * (zde mùže dojít k zaokrouhlovacím chybám!)
   * @return Vrací podíl èitatel/jmonovatel pøetypovaný na int.
   */
  @Override
  public int intValue() {
    return (int) (getNumerator()/getDenominator());
  }
  
  /**
   * Medota floatovì (reálnì) vydìlí èitatel jmenovatelem.  Výsledek pøetypuje na 
   * float, tedy na desetinné èíslo s pøesností typu float. Zaokrouhovací chyby budou
   * relativnì malé (nutno posuzovat pøípad od pøípadu).
   * 
   * @return Vrací desetinnou podobu podílu èitatel/jmonovatel - dotavý typ float.
   */
  @Override
  public float floatValue() {
    return  (getNumerator()/(float)getDenominator());
  }

  /**
   * Medota doublovì (reálnì) vydìlí èitatel jmenovatelem.  Výsledek pøetypuje na 
   * double, tedy na desetinné èíslo s pøesností typu double. Zaokrouhovací chyby budou
   * relativnì malé (nutno posuzovat pøípad od pøípadu). Toto je preferovaný zpùsob
   * pøevodu na desetinné místo než metoda {@link #floatValue()}
   * 
   * @return Vrací desetinnou podobu podílu èitatel/jmonovatel - dotavý typ double.
   */
  @Override
  public double doubleValue() {
    return  (getNumerator()/(double)getDenominator());
  }

  /* **** blok metod aritmetických a logických operací **** */

  /**
   * Metoda vrátí znaménko zlomku. Jeli zlomek ostøe vìtší jak nula vrátí +1, je-li
   * nula vrací nula, je-li záporný vrací -1. (Realizováno funkcí signum() ze tøídy
   * Long).
   * 
   * @return Funce vrací znaménko zlomku
   */
  public int signum() {
    return Long.signum(getNumerator());
  }
  
  


  /* **** metoda main() **** */

  public static void main(String[] args) { 
    System.out.println(new SPSFractionLong(-1L,219).toString(-30));
  }
  
}


