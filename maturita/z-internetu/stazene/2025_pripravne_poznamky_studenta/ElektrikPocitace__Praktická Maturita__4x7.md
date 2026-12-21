# 4x7 Segment code

Funduino Pins
- Latch 4
- CLK 7
- Data 8
# S Interrupt
- Hlavička
---
```
#define pinLatch 4
#define pinClk 7
#define pinData 8

//Kolikátý segment se má rozsvítit
byte seg = 0;
//Jaká číselná hodnota má svíťit na semgentu po cifrách
byte tsdj[4];

//Index reprezentuje číslo, které se zobrazí mapaSegment[8] -> Číslo 8
const byte mapaSegment[13] = {0xC0, 0xF9, 0xA4, 0xB0, 0x99, 0x92, 0x82, 0xF8, 0x80, 0x90, 0xFE, 0xBF, 0xFF};
//Říká, jaký segment se zaktivuje
const byte mapaCisloSeg[] = {0xF1, 0xF2, 0xF4, 0xF8};
//Určuje, kolikrát za sekundu se vyvolá interrupt. Není určen ve HZ
int timer2_counter;

//Serial veci
int number = 0;
```
---
- ISR
---
```
//Připraví interrupt
void initTimer() {
  noInterrupts();

  TCCR2A = 0;
  TCCR2B = 0;
  timer2_counter = 240;   // Nastaví interrupt na 200 HZ
  TCNT2 = timer2_counter;
  TCCR2B |= (1 << CS22) | (1 << CS21) | (1 << CS20);
  TIMSK2 |= (1 << TOIE2);

  interrupts();
}

//ISR Vektor pro Timer 2 Overflow
ISR(TIMER2_OVF_vect) {
  TCNT2 = timer2_counter;
  if (++seg > 3) seg = 0;
  zapisCisloNaSegment(seg, tsdj[seg]);
}
```
---
- 7x4 methody na zobrazení
--- 
```
void zapisCisloNaSegment(byte segment, byte hodnota) {
  digitalWrite(pinLatch, LOW);
  shiftOut(pinData, pinClk, MSBFIRST, mapaSegment[hodnota]);
  shiftOut(pinData, pinClk, MSBFIRST, mapaCisloSeg[segment]);
  digitalWrite(pinLatch, HIGH);
}
//Se zanedbání nul
void SendNumberToDisplay(int cifra) {
  tsdj[0] = 12;
  tsdj[1] = 12;
  tsdj[2] = 12;
  tsdj[3] = 12;

  for (int m = 3; m >= 0; m--) {
    tsdj[m] = cifra % 10;
    cifra /= 10;
	if(cifra == 0)
      break;    
  }
}
```
---
- Setup a Update
---
```
void setup() {
  Serial.begin(9600);

  pinMode(pinLatch, OUTPUT);
  pinMode(pinClk, OUTPUT);
  pinMode(pinData, OUTPUT);

  while (!Serial) { }

  //Bude zobrazovat 1111
  number = 1111;
  SendNumberToDisplay(number);

  initTimer();
}
void loop() {
  if (Serial.available() > 0) {
    String serialIn = Serial.readString();
    number = serialIn.toInt();
    SendNumberToDisplay(number);
  }
}
```
---
# Bez Interruptu
- Hlavička
---
```
//ovladaci piny displeje
#define LATCH 4
#define CLOCK 7
#define DATA  8

int number = 0;

//spocitane hodnoty pro cifry 0 - 9
byte cisla[] = {0xC0, 0xF9, 0xA4, 0xB0, 0x99, 0x92, 0x82, 0xF8, 0x80, 0x90};
//pozice pro jednotlive segmenty
byte pozice[] = {0x08, 0x04, 0x02, 0x01};
```
---
- Metody pro segmenty
---
```
//pomocna funkce pro zapis jedne cifry na jednu pozici
void writeNumberToSegment(int segment, int value) {
  //osetreni vstupu
  segment = constrain(segment, 0, 3);
  value = constrain(value, 0, 9);
  //zvedneme zavoru
  digitalWrite(LATCH, LOW);
  //posleme cislo
  shiftOut(DATA, CLOCK, MSBFIRST, cisla[value]);
  //posleme ktery segment sviti
  shiftOut(DATA, CLOCK, MSBFIRST, pozice[segment]);
  //zavri zavoru
  digitalWrite(LATCH, HIGH);
}

void writeNumberToDisplay(int value) {
  value = constrain(value, 0, 9999);
  for(int i = 0; i < 4; i++) {
    writeNumberToSegment(i, (value % 10));
    value /= 10;
  }
}
```
---
- Update a Setup
---
```
void setup() {
  Serial.begin(9600);

  pinMode(LATCH, OUTPUT);
  pinMode(CLOCK, OUTPUT);
  pinMode(DATA, OUTPUT);
  
  while (!Serial) { }
}

void loop() {

  if (Serial.available() > 0) {
    String serialIn = Serial.readString();
    number = serialIn.toInt();
  }
  // zobrazovani hodnoty
  writeNumberToDisplay(number);  
}
```
---