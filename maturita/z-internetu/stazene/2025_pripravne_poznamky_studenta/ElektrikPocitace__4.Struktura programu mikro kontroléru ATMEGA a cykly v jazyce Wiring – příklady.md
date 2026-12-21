- ! Hrozně málo
# Struktura programu
## Bez přerušení
- Normální program, který neutilituje externí přerušení.
```
#include <Arduino.h>
#include <LiquidCrystal_I2C.h>

LiquidCrystal_I2C lcd(0x27, 16, 2); // I2C address 0x27, 16 column and 2 rows

void WriteToLcd(String s);

void setup() {

  Serial.begin(9600);
  lcd.init();
  lcd.backlight();

}
void loop() {

  if(Serial.available()){
	String s = Serial.readString();
    WriteToLcd(s);
    Serial.println("Received data: " + s);
  }
}
void WriteToLcd(String s){
  lcd.clear();
  lcd.setCursor(0,0);
  lcd.print(s);
}
```
## S přerušením
- Program, který implementuje [[8.Přerušovací systém mikro kontroléru ATMEGA a přerušovací systém PLC  WAGO#Interrupt Service Routine|Interrupt Service Routine]]
```
ISR(TIMER1_OVF_vect)
{
  TCNT1 = 25535;
  Voltage = (analogRead(A0) * 5) / 1023;
  Serial.print("Voltage = ");
  Serial.print(Voltage);
  Serial.println(" v");
}

void setup()
{
  TCCR1A = 0;           // Init Timer1
  TCCR1B = 0;           // Init Timer1
  TCCR1B |= B00000010;  // Prescalar = 8
  TIMSK1 |= B00000001;  // Enable Timer Overflow Interrupt
  TCNT1 = 25535;
  Serial.begin(9600);
}

void loop()
{

  // Do Nothing
}
```
----
# Cykly
- @ Cyklus je kousek kodu, který se může opakovat několikrát v závislosti ně nějaké podmínce
- Rozdělují se na <font color="#ffff00">s podmínkou na začátku nebo na konci</font>
## Podmínka na začátku
### For loop
- @ Cyklus se opakuje, dokud je splňěna podmínak i <= 255. Při každé iteraci cyklu se přičte k i 1
```
for (int i = 0; i <= 255; i++) {
	Serial.println(i);
	delay(10);
}
```
### While
- @ Cyklus se opakuje, dokud je splněna podmínka var < 200
```
var = 0;
while (var < 200) {
  var++;
  Serial.println(var);
}
```
## Podmínka na konci
- ! Tyto cykly se vyznačují tím, že vždy porběhnou, alespoň 1
### Do while
- @ Cyklus proběhne, alespoň jednou. A zastaví se až nebude splňěna podminka i < 255
```
int i = 0;
do {
	i++;
	Serial.println(i);
} while (i < 255);
```