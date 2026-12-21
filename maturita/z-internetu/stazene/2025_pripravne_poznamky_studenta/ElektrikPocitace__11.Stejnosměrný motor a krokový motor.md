- @ Motory mění elektřinu na mechanickou práci
- ! Servo má bejt nebo ne
# Stejnosměrný motor
- @ Elektrický motor skládající se z <font color="#ffff00">rotoru</font>(pohyblivá část motoru) a <font color="#ffff00">statoru</font>(statická část motoru).
- Stator je tvořený z <font color="#ffff00">permanentního magnetu</font>. Na každé straně s opačnou polaritou
- Rotor je tvořen z <font color="#ffff00">elektromagnetu</font>
- Je napájen <font color="#ffff00">stejnosměrným napětím</font>
- [https://www.youtube.com/watch?v=CWulQ1ZSE3c]
- ! Neumožňuje posun jen o daný kousek nebo zjisti v jaké pozici se nachází
## Jak funguje
- Rotor se skládá <font color="#ffff00">z mnoha destiček, kde každá funguje jako samostatný elektromagnet.</font>
- Vždy je na <font color="#ffff00">jednu destičku přiveden elektrický proud</font>, který zaktivuje elektromagnet.
- Elektromagnet bude mít, takovou polaritu, aby se <font color="#ffff00">začal otáčet.</font>
- Při otočení se elektrický kontakt<font color="#ffff00"> dotkne jiné destičky</font>, která zaktivuje svůj elektromagnet.
- Takto pokračujeme dokola
![[Pasted image 20241009102741.png]]
---
- Funguje na základě magnetismu
- A přepolovávání cívek a generováním magnetického pole se součástky se přitahují a odpuzují . 

![[Pasted image 20241009102802.png]]
### Řízení otáček motoru
> Otáčky jsou přímo úměrné napětí, takže se dají <font color="#ffff00">zvýšit vyšším napětím nebo cívkou s více závity</font>
> Na arduinu se tohle dělá pomocí <font color="#ffff00">PWM</font> (Pulse width moduldation) (analog write) 
> V Idle čase se motor nestihne zastavit a tím děláme rychlost

### Řízení směru motoru
> Směr se většinou řídí <font color="#ffff00">H-můstkem.</font>
> H-můstek je schopen<font color="#ffff00"> přepólovat motor</font> a tím otočit směr otáčení. Toto udělá pomocí switchů
> H-můstek může také spínat vyšší napětí skrz motor

![[Pasted image 20241009104141.png]]

---
### Simulace stejnosměrného motoru
Piny
- PWM - Kontrola otáčky. Ovládá se PWM
- DIR - Ovládá směr otáčení motoru
	- LOW - Po směru hodinových ručiček
	- HIGH - Protisměru směru hodinových ručiček
- ENC - Endkóder motoru 
	- Není povinný pin 
	- Generuje obdelníkové pulzy
	- Za 360 otáček se změní LOW a HIGH perioda 8x krát(celkem 16 změn low high)(pootočení o 22.5°)

# Krokový motor
- @ Typ motoru, u který umožňuje<font color="#ffff00"> přesné otáčení motoru</font>.
- Funguje na <font color="#ffff00">bázi elektromagnetismu</font>
- Skládá se ze 2 částí
	- Rotor -  Otáčecí část
		- <font color="#ffff00">Permanentní magnet</font>
		- Má 2 částí a obě mají <font color="#ffff00">opačnou polaritu magnetu</font>
		-  Každá část má <font color="#ffff00">zoubky</font> a obě části jsou od sebe posonuty o půl zobku
		  ![[Pasted image 20250311180154.png]]
	- Stator - Statická část s cívkami
		- Má také <font color="#ffff00">zoubky</font>
- Dělí se na unipolární a bipolární
- K arduinu je většinou unipolární
- $ Používá se třeba v 3D tiskárnách
## Otáčení motoru
- Při puštění<font color="#ffff00"> napětí do cívek statoru</font> se otočí rotor o jeden<font color="#ffff00"> zoubek</font>
- <font color="#ffff00">Né všechny cívky dostanou napětí</font> ve stejný moment. Tím jaké cívky dostanou napětí se dá určit, <font color="#ffff00">kam se motor otočí.</font>
- <font color="#ffff00">Postupným přepínáním cívek se motor otáčí</font>
---
### Princip
- Spínáme napětí v cívkách statoru a rotor vyrobený z magnetického materiálu se otáčí k zaplém magnetu na statoru
- Cívky se postupně spínají a tím se otáčí rotor.
- Jsou tam jen 4 cívky, ale otáčí se jen o jeden zoubek motoru

# Servo motor
- NENÍ u otázky k maturitě
- $ Lze <font color="#ffff00">nastavit úhel otočení</font>
> Motory které jsou na nastavování úhlu
> 	Většinou 0 - 180°

- Vevnitř motoru je [[#Stejnosměrný motor]] a Potenciometr s kontrolerem
- Dá se připojit na jakýkoliv pin
# Include
- Princip všech motorů
- Jak se ovládá servo

