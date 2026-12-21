# Select Sort
- <font color="#ffff00">Jednoduchý řadící algoritmus</font>
- Hledá <font color="#ffff00">nejmenší</font> nebo <font color="#ffff00">největší</font> prvek
	- Přesune ho na začátek nebo na konec

> Časová složitost je O(N^2)
> Paměťová složitost O(N)
> Není stabilní
> Je inplace

- Vhodné pro <font color="#ffff00">malých obnosů data</font>

# Bubble Sort
- <font color="#ffff00">Nejvyšší</font> prvek <font color="#ffff00">vystoupá</font> nahoru
- Pokud číslo vpravo je menší než to vlevo čísla prohodí.
> Časová komplexita O(N^2)


# Insert Sort
- Vkládá prvky do seřazené části pole.
- Vkládá je tak, aby bylo pořád seřazení

> Složitost 
> Time O(N^2)
> Space O(N)

# Quick Sort
- Určíme si<font color="#ffff00"> Pivot</font> pivotem rozdělím polem na dvě části
- Pivot je většinou - <font color="#ffff00">První</font> nebo Poslední prvek
- Pole se rozdělí na 2 části a budu mít 2 pole s čísly menšíma a většíma.
- To stejný udělám pro pole větších a menších

> Časová komplexita 
> Avg - O(Log N * N)
> Max - O(N^2)