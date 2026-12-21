# Information

- Je to jedna ze základních <font color="#ffff00">datových struktur</font>
	- Ukládá **Množinu dat**

## Typy polí
	Homogenní X Heterogenní
**Homogenní pole** obsahuje jen prvky <u> <font color="#ffff00">jednoho datového typu</font> </u>
**Heterogenní pole** může obsahovat prvky<font color="#ffff00"> různých datových typů</font>

	Jedn[[3.Datová struktura pole a vyhledávání v poli]]orozměrné X Více rozměrné
Rozdělení jestli pole má jen <font color="#ffff00">jeden rozměr nebo více rozměrů nebo dimenzí</font>.

	Statické x Dynamické
Toto rozdělení určuje jestli pole má <font color="#ffff00">pevnou délku nebo se může zvětšovat či zmenšovat</font>

	Asociativní x Indexované
Toto rozdělení určuje jak se <font color="#ffff00">přistupuje k prvkům v poli</font>



## Vyhledávací algoritmy

### Sekvenční vyhledávání

> Prohledává neseřazené pole, až do té doby než ho najde nebo nenajde I když ho najde tak projíždí až do konce

	Časová komplexit O(N)

### Vyhledávání bez zarážkou

>používá se při vyhledávání v neseřazeném poli

>Ve chvilku kdy se najde hledaný prvek tak <font color="#ffff00">neprojíždí se zbytek pole</font>
	
	Časová komplexit O(N)
### Vyhledání se zarážkou
> Na začátku se <font color="#ffff00">musí přidat hledaný prvek na konec pole</font>. To zajistí, že prvek se vždy najde

	Časová komplexita O(N)
### Binární vyhledávání
> Funguje <font color="#ffff00">jen v seřazeném pole</font>

> Postup
> Vezme prvek s prostředním indexem
> Zkontroluje jestli je hledaný prvek, pokud ano vrátí, jinak
> Zjistí polovinu pole kde bude prvek hledat porovnáním <> a bude hledat v intervalu který jsme si udělali

	Časová kompexita O(Log N)

