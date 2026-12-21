# Soubor
- @ Základní Jednotka pro ukládání dat
- Skládá se z <font color="#ffff00">řady bajtů nebo znaků</font>
- {jméno}.{přípona}
- $ Metadata jsou přidaná data k souboru. Datum vytvoření, vlastník, atd.
	- <font color="#ffff00">Data o datech</font>
## Textové
- <font color="#ffff00">Znaky</font>
- ! Data uložena pomocí Kodových tabulek ![[1.Kódování dat#Kódování dat]]
- Přípony :LiArrowBigRight: .txt, .json
## Binární
- Data uložena v <font color="#ffff00">Bajtech</font>
- $ Použití pro videa, obrázky, spustitelné soubory atd
- přípony .exe, .jpg
# Práce se soubory
- Součástí namespace<font color="#ffff00"> System.IO</font>
## Třídy pro práci se soubory
- V .NET jsou dostupné classy, pro práci se soubory v namespace <font color="#ffff00">System.IO</font>
- File
- Stream Reader
 - StreamWriter
 - FIleStream
### File
- @ File obsahuje metody pro manipulaci se soubory.
	- Move, Copy, Delete
- Také lze <font color="#ffff00">číst i psát data do souboru</font>.
### StreamWriter
- @ Obsahuje metody pro psaní do souborů
- Při zápisu do <font color="#ffff00">neexistenčního souboru jej vytvoří</font>.
	- Write
	- WriteLine
- Je to IDisposable, takže se doporučuje používat uvnitř using, anebo se musí .Close();
### StreamReader
- @ Methody pro čtení ze souboru
- Read()
- ReadLine()
- EndOfStream :LiArrowBigRight: Pokud True, tak jsme přečetli všechny data v souboru
- Je to IDisposable, takže se doporučuje používat uvnitř using, anebo se musí .Close();
### FileStream
- @ Robusní class, která umožňuje čtení i zapisování do souborů
- Používá <font color="#ffff00">byte ne znaky</font>
- Write() - Zápis v bytech
- Read() - Čtení bytů
- Close()