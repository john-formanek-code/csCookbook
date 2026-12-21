# Přerušení
- @ Je event, při kterém se změní to co CPU vykonává.
- CPU půjde <font color="#ffff00">z hlavního úkolu na vedlejší</font>
- ~ Interrupt je, jako kdyby váš úkoly bylo číst knížku a někdo vám najednou zavolal. V tomhle případě si musíte zapamotovat, kde jste skončili, zvednout telefon a telefonovat. Až dotelefonujete, tak se vrátíte přesně tam kde jste skončili a čtete dál.
- Některé interupty se dají zapnou a vypnout, jiné jsou tam vždy a <font color="#ffff00">nedají se vypnou</font>
	- Zapnutelné :LiArrowBigRight: Timer, External Interrupt
	- Zapnuté vždy :LiArrowBigRight: Reset, power failure
## Jak to funguje
 - CPU obdrží příkaz na vykonání přerušení
 - <font color="#ffff00">Uloží se hlavní blok</font> programu
-  Vykonná kód interruptu
- <font color="#ffff00">Vrátí se zpět </font>do hlavního bloku programu
- Pokračuje v operaci
---
## Typy přerušení
### Interní
- @ Tyto přerušení jsou vyvolány pomocí [[6.Čítače časovače – popis, funkce, režimy, generování časového úseku|Časovačů a čítačů]]
### Externí
- @ Tyto přerušení jsou vyvolány pomocí Interrupt Request Pins.
- Pokud se na tomto <font color="#ffff00">ocitne interupt</font> event, tak se ihned <font color="#ffff00">pošle do CPU požadavek</font> na interuptu
---
## Vektory přerušení
- @ Vektor přerušení je ukazatel, jaká adresa se má použít, při vyvolání tohoto typu přerušení.
- Každý typ <font color="#ffff00">přerušení má jinou adresu</font>
- ! Tento vektor určuje<font color="#ffff00"> prioritu</font> daného interruptu
	- Priorita ovlivnuje, který interrupt se vykoná jako první
```
ISR (TIMER1_vect <- Vektor) 
{
    // Handle The Timer1 Interrupt
}

ISR (INT0_vect  <- Vektor)
{
    // Handle The External INT0 Interrupt
}
```

![[Pasted image 20250220225703.png]]

----
## Interrupt Service Routine
- @ Je to metoda, která je zodpovědná za vykonávání interruptu
```
ISR(TIMER1_vect)
{
}
```
---
## Nejčastější zdroje přerušení u Arduina
- IRQ - Externí přerušení na pinu
![[Pasted image 20250220230050.png]]
- Timer Overflow
	- Interrupt při přetečení časovače
## Nejčastější zdroje přerušení u PLC Wago
- Interrupt na časovač
## Použití
- $ 
  > Měření s přesností
  > Akce po zmáčknutí tlačítka, která se musí provést ihned

# Činnost přerušení
![[Pasted image 20250220231017.png]]