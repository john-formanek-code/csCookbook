- Simolované v UnoArduSimu
	- Musí mít zapnutý backpack
	- Type 0
- Metody na používání pomocí 
Výpis na LCD
---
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
---