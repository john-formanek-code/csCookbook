- Potenciometr varcí hodnoty 0 - 1023
- Potřebuje analogový pin jako vstup
---
```
#include <Arduino.h>

void setup() {
  Serial.begin(9600);
  while(!Serial){}
  pinMode(A5,INPUT);
}

void loop() {
  int k = analogRead(A5);
  Serial.println(String(k));
}

```
---