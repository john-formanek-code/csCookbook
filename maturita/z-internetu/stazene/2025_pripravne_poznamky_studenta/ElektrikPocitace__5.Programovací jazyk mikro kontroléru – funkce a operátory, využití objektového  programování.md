# Metoda a Funkce
- @ Metoda i funkce, je část kódu, která není v hlavním bloku programu, ale můžeme ji z něj zavolat. Říkáme jim podprogramy
## Metoda
- @ Metoda je podprogram, který je spjat s nějakým objektem. Má provést nějakou činnost na daném objektu.
- Je volán <font color="#ffff00">na objektu</font>.
```
void WriteToSerial(String text)
{
	Serial.println(text); //Tohle je metoda println na objektu Serial
}
```
## Funkce
- @ Funkce je podprogram, který je volán svým jménem a není spjatý s objektem. Něco vypočítá nebo udělá nějakou logickou operaci a vrací hodnotu, ale nemusí.
- Je volaná <font color="#ffff00">v statické paměti</font>
```
void loop(){
int k = SumNumbers(5,9,8); //Tohle je volání funkce
}
int SumNumbers(int a, int b, int c)
{
	return a + b + c;
}
```

# Operatory
## Aritmetické
- Prefix a Postfix
	- i++;
	- ++i;
- + :LiArrowBigRight: 1 + 1 = 2
- - :LiArrowBigRight: 1 - 1 = 0
- * :LiArrowBigRight: 3 * 5 = 15
- / :LiArrowBigRight: 15 / 3 = 5
	- Floatove
		- 14 / 3 = 4.66666
- \% :LiArrowBigRight: 14 / 3 = 2 
- Sqrt
- Pow
## Logické
- 0 = FALSE
- 0 < = TRUE
- Not :LiArrowBigRight: Negace
	- \!  - !True = False
- OR :LiArrowBigRight: Alespoň 1
	- || - True || False = TRUE
	- || - True || True = TRUE
	- || - False || False = False
- AND :LiArrowBigRight: Oboje 
	- \&& - True && False = FALSE
	- \&& - True && True = TRUE
	- \&& - False && False = False
- XOR
## Bitové
- Bitový And & :LiArrowBigRight: <font color="#ffff00">Logický AND pro každý bit</font>
	- 1011 & 1100 = 1000
- Bitový Or | :LiArrowBigRight: <font color="#ffff00">Logický OR pro každý bit</font> 
	- 0101 | 1101 = 1101
- Bitový Not ~ :LiArrowBigRight: <font color="#ffff00">Negace kaýdého bitu</font>
	- \~ 1010 = 0101
- Bitový XOR
- Posuvy
	- <<
	- >>
# OOP
- @ Object oriented programming je cesta jak seskupit data a metody. Tyto metody pak provádějí operace na těchto datech.
- Instance objektů
- Polymorfismus
- Používá se ve <font color="#ffff00">formě knihoven</font>
- $ Použití je v wiringu třeba 
	- LiquidCrystal lcd