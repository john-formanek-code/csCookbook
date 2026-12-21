- Čísla se generují pomocí funkce random
---
```
int array[50];

bool CheckIfNumberExists(int searchedNumber,int maxIndex);

void setup() {
  Serial.begin(9600);
}
int count = 0;
void loop() {

  if(Serial.available() > 0)
  {
    count = Serial.readString().toInt();
  }
  delay(2000);

  for (int i = 0; i < count; i++) {
    bool setValue = false;
    while(!setValue)
    {
      long generatedNumber = random(0,100);
      array[i] = generatedNumber; 
      setValue = CheckIfNumberExists(generatedNumber,i);
    }
  }  

  for (int i = 0; i < count; i++) {
    Serial.print(String(array[i]) + " ");
  }
  Serial.println();
}

bool CheckIfNumberExists(int searchedNumber,int maxIndex){
  for(int i = 0; i < maxIndex;i++)
  {
    if(array[i] == searchedNumber)
      return false;    
  }
  return true;
}
```
---