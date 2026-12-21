- Pinmode se musí dát na input
- Zjistím stav tlačítka pomocí analogRead() vrátí int v rozsahu 0 - 1023
## Bez interruptu
---
```
#define btnPin A1

int lastState = 0;
void setup()
{
  Serial.begin(9600);
  pinMode(btnPin, INPUT);
}

void loop(){
  if(lastState != digitalRead(btnPin))
  {
    lastState = digitalRead(btnPin);
    Serial.println("Button pressed");
    delay(50);
  }
}
```
---
## S Interruptem
---
```
void setup() {
      pinMode(ledPin, OUTPUT);
      pinMode(interruptPin, INPUT_PULLUP);
      attachInterrupt(digitalPinToInterrupt(interruptPin), blink, CHANGE);
    }

    void loop() {
      digitalWrite(ledPin, state);
    }

    void blink() {
      state = !state;
    }
```
---