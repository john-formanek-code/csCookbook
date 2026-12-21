- @ Čítač a časovač jsou součástky, které se používají pro přesné měření času.
- <font color="#ffff00">Přičítají 1 při změně hodinového signálu</font>
- Každý typ arduina má <font color="#ffff00">jiné časovače a čítače</font>
- Arduino UNO
	- Timer0 - 8 bit
	- Timer1 - 16 bit
	- Timer2 - 8 bit
- $ Měření časového úseku, spozdění, dynamické displaye, PWM
![[Pasted image 20250319093738.png]]
# Čítač
- @ Čítač má externí zdroj hodinového signálu
# Časovač
- @ Časovač má interní zdroj hodinového signálu
# Předdělička
- @ Součástka, který je schopná simulovat snížení frekvence signálu, podle kterého se měří časové úseky.
- Používá se k <font color="#ffff00">prodloužení času před přetečením</font>. 
- Pokud by timer běžel na <font color="#ffff00">systémové frekvenci</font>, generoval by <font color="#ffff00">hrozně moc</font> [[8.Přerušovací systém mikro kontroléru ATMEGA a přerušovací systém PLC  WAGO|Přerušení]]
- Každý <font color="#ffff00">timer</font> má<font color="#ffff00"> svojí předděličku</font>
![[Pasted image 20250318180144.png]]

# Přerušení s čítači a časovači
- @ Čítače a časovače jsou schopni <font color="#ffff00">generovat několik různých interrupt vektorů</font>.
- Overflow - Přetečení maximální hodnoty.
- COMPA - <font color="#ffff00">Porovnává registr timeru</font> k hodnotě, při <font color="#ffff00">stejné hodnotě se vyvolá interrupt</font>
- COMPB - Porovnává registr timeru k hodnotě, při stejné hodnotě se vyvolá interrupt
- CAPT - Timer odchytil změnu stavu na pinu
	- Toto vyvolá interrupt, který posune hodnotu timeru 


# Režimy 
- @ Arduino má několik režimů časovačů a čítačů
	- Timer Mode
	- Counter Mode
	- Out Compare(PWM) Mode
	- Input Capture Unit Mode
- ! Ne každý timer se dá použít pro všechny rezimi
## Timer Mode
- @ Timer má zdroj hodinového signálu interní taktovací frekvenci.
- <font color="#ffff00">Může používat předděličku</font>
- Při přetečení se začíná znovu počítat od 0 
- $ Generování fixního časového úseku
- ! Nevím jestli jsou potřeba rovnice pro počítání

---
## Counter Mode
- @ Timer má zdroj hodinového signálu externí pin.
- <font color="#ffff00">Může používat předděličku</font>
- Tyto piny jsou označeny <font color="#ffff00">T0(INT0), T1(INT1)</font>
- $ Používá se k počítání změn signálu na pinu, třeba z tlačítka(Interupt pins)
---
## PWM Output Compare
- @ Timer má zdroj hodinového signálu interní takt.
- Timer <font color="#ffff00">běží volnoběhem po celou dobu</font>.
- Každý timer je schopen mít 2 PWM piny na starost.
- $ Používá se na generování PWM signálu
## Input Capture Unit
- @ Timer má zdroj hodinového interní takt. Tento režim se používá na odchytávání časového úseku mezi událostmi.
- Timer běží na <font color="#ffff00">volnoběh po celou dobu</font>
- Při změně na pinu se uloží hodnota timeru do registru ICR
- $ Měření duty cycle, měření frekvence
# Generování časového úseku
- Pomocí millis a micros
- Interrupt
	- Dlouhé časové úseky
		- Více přetečení timerů
	- Krátké časové úseky
		- Jedno přetečení timeru
# Include
- Definice čítač a časovač
	- Vlastnosti
- Blokové schéma a popis funkce
- Režimy čítačů a časovačů   
	- Použití 
- Generování časového úseku
	- Princip s i bez čítače a časovače