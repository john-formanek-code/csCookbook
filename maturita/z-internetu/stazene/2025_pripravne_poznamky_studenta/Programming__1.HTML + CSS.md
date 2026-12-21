- @ HTML - Hyper text markup language je jazyk, který se používá pro <font color="#ffff00">vytváření struktury webových stránek</font>
- @ CSS - Cascading Style Sheets je jazyk, který se používá pro <font color="#ffff00">upravení vzhledu webových stránek</font>
# HTML
- Hyper Text Markup Language
- Interpretovaný jazyk
> Určuje strukturu webových stránek

### Struktura kodu
> \<!DOCTYPE html>
> [html]
> >[head]
> >[/head]
> >[body]
> >[body]
>  
> [/html]

---
### Tagy
> Nepárové tag nemá uzavírací tag a neuzavírají obsah
> Párové tagy mají uzavírací i otevírací tag a má obsah, který potom uzavře

- h1 - Nadpis
- p - Odstavec
- a - link
- img - obrázek
### Seznamy
- ul - Unoredred list
- ol - Ordered list1
### Tabulka
- tr - Table Row
- Th - Table header
- Td - Table data

| Company                    | Contact         | Country |
| -------------------------- | --------------- | ------- |
| Alfreds Futterkiste        | Maria Anders    | Germany |
| Centro comercial Moctuzema | Francisco Chang | Mexico  |
:LiArrowBigDown: :LiArrowBigDown: :LiArrowBigDown:
```
<table>  
  <tr>  
    <th>Company</th>  
    <th>Contact</th>  
    <th>Country</th>  
  </tr>  
  <tr>  
    <td>Alfreds Futterkiste</td>  
    <td>Maria Anders</td>  
    <td>Germany</td>  
  </tr>  
  <tr>  
    <td>Centro comercial Moctezuma</td>  
    <td>Francisco Chang</td>  
    <td>Mexico</td>  
  </tr>  
</table>
```
---
### Formuláře
- Atrubity
	- Method - Jak se odesílají data na server
		- HTTP: GET nebo POST
	- Action - Určuje kam se data odešlou
#### Vstupní prvky
- Textbox
- Password
- Email
- Url
- Numnber
- Checkbox
- Radio button
- Submit 
- Reset
- Text Area

---
# CSS - Cascading Style Sheets
- @ Jazyk, který se používá pro úpravu vzhledu webových stránek.
## Propojení
- <font color="#ffff00">Inline</font>
- <font color="#ffff00">Interní</font>
- <font color="#ffff00">Externí</font>
- CSS se dá <font color="#ffff00">použít 3 způsoby</font>
	- Inline - CSS je definováno přímo na html prvku
		- \<div style="color:red;">
	- Interní - CSS je definováno v hlavičce HTML souboru 
		- \<style>div { color:red; }\</style>
	- Externí - CSS je definováno v externím souboru, který se připne k HTML
		- \<link rel="stylesheet" href="styles.css">
## Selektor použití v CSS
- @ Selektor říká, který prvek bude používat daný CSS styl.
- Jsou 3 typy selektorů
	- Class
		- Váže se na <font color="#ffff00">elementy, ke kterým byl přidělen</font>
		- .myClass {color: red; }
	- Element
		- Váže se na <font color="#ffff00">všechny elementy určeného typu</font>
		- div { color: red; }
	- ID
		- Je to <font color="#ffff00">jedinečný identifikátor elementu</font>
		- Váže se <font color="#ffff00">na ID attribut v html</font>
		- \#menu {color: red; }
## Box model
- @ Box model udává jak se budou prvky zobrazovat na webové stránce
- Základní veličiniy jsou 
	- Content
		- Obsah prvku
	- Padding
		- prostor mezi content a border
	- Border
		- Ohraničení prvku
	- Margin
		- Mezera za ohraničení prvku
		- Ovlivňuje <font color="#ffff00">vzádlenost ostaních prvků</font>
![[Pasted image 20250306140509.png]]

## Základní úpravy
Změna barvy textu v nadpisech
```
h1
{
color: red;
}
```
Zarovnání textu na střed a podtrhne ho v classe ludek
```
.ludek{
text-align: center;
text-decoration-line: underline;
}
```
