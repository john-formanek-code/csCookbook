# PWM
- Dají se použít jen jen piny s vlnovkou
- Pomocí analogWrite()
- Měnění barvy ledky
---
```
#define rPin 5
#define gPin 6
#define bPin 9

int currentIndex;

void setup() {
  // put your setup code here, to run once:
  pinMode(rPin,OUTPUT);
  pinMode(gPin,OUTPUT);
  pinMode(bPin,OUTPUT);
}

void loop() {
  delay(1000);
  currentIndex++;
  if(currentIndex >= 5)
  {
    currentIndex = 5;
  }
  for (int r = 0; r < 255; r++) {
    for (int g = 0; g < 255; g++) {
        for (int b = 0; b < 255; b++) {
          analogWrite(rPin,r);
          analogWrite(gPin, g);
          analogWrite(bPin, b);
          delay(1);
      }
    }
  } 
}
```
---