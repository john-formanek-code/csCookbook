# Dynamický display
- @ Periferie s dynamickým přístupem využívají setrvačnosti lidského oka. To tím způsobem, že se části displaye <font color="#ffff00">velmi rychle za sebou přepínají</font> a oko to vídí <font color="#ffff00">pořád svítit.</font>
# 3x7, 4x7, 8x7 - Připojení přes 8 kabelů
- @ 7 Segmenotové displaye, které používají <font color="#ffff00">dekodery na vytvoření znaku z 4 bitů</font>.
- Modul obsahuje 4 datové kabely a výběrové kabely a desetinou čárku u 3x7.
- 3x7
	- Každý segment má <font color="#ffff00">svůj výběrový pin</font> a výbraný má ještě <font color="#ffff00">možnost desetinné čárky</font>
		- Logická 0 zaktivuje display
	- 4 Datové, 3 Výběrové, 1 desetinná čárka
	  ![[3x7.png]]
- 4x7
	- Každý segment má <font color="#ffff00">svůj výběrový pin</font>
		- Logická 0 zaktivuje display
	- 4 Datové, 4 Výběrové
	  ![[4x7.png]]
- 8x7
	- <font color="#ffff00">Dekoder určí podle 3 výběrových pinů, jaký segment se má zaktivovat</font>
		- Logická 1 potlačí zobrazení
	- 4 Datové, 3 Piny pro výběr, 1 pro potlačená všeho
	  ![[8x7.png]]
## Program pro 4x7
- @ Program musí v<font color="#ffff00"> pravidelných intervalech rozsvícet jednotlivé segmenty</font>.

## 5x7 Matice
- @  Modul, který je matice 5 sloupců a 7 řádků.
- Matice má <font color="#ffff00">pin pro každý sloupec i řádek a 1 pro aktivaci</font>
- Dekoder reaguje na vzestupné hrany a při každé <font color="#ffff00">vzestupné hraně vyšle signál na zobrazení dalšího sloupce</font>.
- Pokud je zaktivován<font color="#ffff00"> pin pro řádek, tak je ve vybraném sloupci rozsvícena ledka na tomto řádku</font>.
  ![[5x7.png]]
# LCD Display
- @ LCD display je periferie na které se dají zobrazovat znaky nebo symboly
- Jsou v několik velikostech :LiArrowBigRight: <font color="#ffff00">16x2,16x4, 20x2, 20x4, </font>
- Je možné komunikovat pomocí <font color="#ffff00">několika protokolů</font>
	- [[7.Sériová komunikace RS232 a komunikace s využitím sběrnic#I2C - Inter-Integrated Circuit|I2C]]
	- D4
	- [[7.Sériová komunikace RS232 a komunikace s využitím sběrnic#SPI - Serial Peripheral Interface|SPI]] - Nevím jestli se používá
## Ovládání pomocí I2C
- @ Je použita [[7.Sériová komunikace RS232 a komunikace s využitím sběrnic#I2C - Inter-Integrated Circuit|I2C]] sběrnice pro ovládání displaye
- ! Pro ovládání LCD pomocí I2C musí mít display<font color="#ffff00"> shield</font> s I2C převodníkem.
- Ovládáme přes externí knihovnu
	- <font color="#ffff00">AdafruitLCDI2C</font>
```
#include <Adafruit_LiquidCrystal.h>

Adafruit_LiquidCrystal lcd(0x20);

void WriteToLcd(String firstLine, String secondLine);

void setup() {

	Serial.begin(9600);  

	lcd.begin(20, 4);

	while(!Serial){	}
}

void loop() {
	if(Serial.available() > 0)
	{
		String s = Serial.readString();
		WriteToLcd("Ludek", s);
	}
}

void WriteToLcd(String firstLine, String secondLine)
{
	lcd.clear();
	lcd.setCursor(0,0);
	lcd.print(firstLine);
	lcd.setCursor(0,1);
	lcd.print(secondLine);
}

```
## Ovládání pomocí D4
- Potřebuje <font color="#ffff00">4 datové kabely a 3 další</font>
- ! Lze komunikovat jen s <font color="#ffff00">1 displayem</font>

# Include
- Definice periferie s dynamickým přístupem
	- Vlastnost a jak funguje
- Připojení LCD displaye
	- Druhy
	- Princip ovládání pomocí I2C a D4
	- Co se musí udělat v kodu - Deklarace, inicializace