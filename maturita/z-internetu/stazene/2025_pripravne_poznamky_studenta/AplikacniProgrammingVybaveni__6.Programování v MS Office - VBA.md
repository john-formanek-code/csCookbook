---
tags:
  - VBA
  - APV
---
# Overview
# Details
- **Visual Basic for Applications**
- Je to ==Interpretovaný jazyk== NE COMPILER -Potřebuje Access nebo Excel aby fungoval
- Zaměřený na událost(Jako eventy ve win forms) a objeky
---
## Datové typy
- Byte - 8
- Boolean - 16b
- Integer -16b
- Long - 32b
- Single(float) - 32b
- Double - 64b
- String
- Atd...

 > Proměnná
 > Deklarace: Dim [jmeno] as [datatype]
 
 ![[VBA_operatory.pdf]]
## Metody
### Definice metody
- Private Sub Otavri_OnClick()
### GoTo
> Bezpodmíněčný odskok v methodě

### On Error
> Zachytává chyby

	On Error{GOTO}
## Cykly
- If - then - else

- Select Case - Case - End Select
- Do  - Loop
- While - Wend
> While
> __ prikaz
> Wend


- For - Next
> For i=start To end Step 1
   __ Prikaz
   Next i

- Fore each - Next
> For Each stuff In group
> -- Prikaz
> Next stuff
## Formuláře
> Message box
> Jsou rozděleni na Title, Promt, Buttons

## Elementy
### Lable
Důležité atributz
> Caption
### Textbox
> Value

