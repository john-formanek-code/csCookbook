- ! PLC detekce - Jenom Fukční blok
- ! Zdá se mi že toho je málo
# Signál
- @ Signál je velikost napětí na pinu nebo takhle někde.
- Signál má <font color="#ffff00">vzestupnou hranu a sestupnou hranu</font>
	- Vzestupná hrana je když signál jde z LOW -> HIGH
	- Sestupná hrana je když signál jde z HIGH -> LOW ![[Pasted image 20250220230050.png]]
- Frekvence signálu je čas mezi dvouma vzestupnýma nebo sestupnýma hranama ![[Frekvence.png]]

## PWM
- @ Pulse Width Modulation, je metoda využívaná analogovými piny. PWM simuluje nižší napětí na pinu. 
- PWM funugje následovně
- $ Pokud chceme 2.5V z 5V tak pin bude polovinu času ve stavu vyplém a polovinu zaplém. Neboli <font color="#ffff00">duty cycle</font> bude 50%.
# Ideální vs reálný vstupní signál
- @ Při vstupu, třeba při stisknutí tlačítka by signál vystřelil přímo na HIGH, ale to s v reálném světě neděje.
- Vždy jsou mikrozáchvěty v tlačítku, takže signál nikdy není perfektní
![[Pasted image 20250221112316.png]]
# Detekce hrany v ARUDINU
## Hardwarová
- $ Hardwarová detekce hrany se dělá pomocí IRQ pinů, neboli [[8.Přerušovací systém mikro kontroléru ATMEGA a přerušovací systém PLC  WAGO|Přerušením]]
- Na arduino UNO k tomu <font color="#ffff00">slouží pin 1 a 2</font>. 

- $ Tato ukázka spustí interrupt na RISING edge
```
void setup()
{
  attachInterrupt(digitalPinToInterrupt(BTN_PIN), INT0_ISR, RISING);
}

void INT0_ISR(){

}
```
## Softwarová detekce
- $ Je to nejraději dělám přes reversní if
- Čekáme na změnu signálu
```
bool lasetState;

//Ptam se na hodnotu
void loop(){
	if(lastState != digitalRead(BtnPin))
	{
		lastState =digitalRead(BtnPin);
		ChangeHrana();
	}
}

//Zabije to program
void loop(){
	while(digitalRead(BtnPin) == LOW)
	{
		delay(50);
	}
	
	//Rising edge
	while(digitalRead(BtnPin) == HIGH)
	{
		delay(50);
	}
	//Sestupná hrana	
}

void ChangeHarana(){
	Serial.println("Hrana");
}
```

# Detekce hrany v PLC WAGO
- @ V PLC jsou předpřipravné bloky pro detekci hrany
- F_TRIG - Trigger pro Falling edge
- R_TRIG - Trigger pro Rising edge
	- Pošlou <font color="#ffff00">jedničku na délku jednoho strojového cyklu</font> PLC při chytnutí rising edge 