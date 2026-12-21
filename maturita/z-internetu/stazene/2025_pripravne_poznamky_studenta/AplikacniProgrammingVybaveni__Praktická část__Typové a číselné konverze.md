- Číslo na hex/binary/octal
---
```
Dim cislo = 255
Dim hexNumber as String;
Dim octalNumber as String;
Dim binarNumber as String;

//Prevede cislo na hexa
hexNumber = Hex(cislo);
//Hexa na cislo &HFF vrátí 255
cislo = Hex('&H' + hexNumber);

//Prevede cislo na octal
octalNumber = Oct(cislo);
//Hexa na cislo &OFF vrátí 255
cislo = Oct('&O' + octalNumber);

//Decimal to binary
Function Dec2Bin(ByVal DecimalIn As Variant, _
              Optional NumberOfBits As Variant) As String
    Dec2Bin = ""
    DecimalIn = Int(CDec(DecimalIn))
    Do While DecimalIn <> 0
        Dec2Bin = Format$(DecimalIn - 2 * Int(DecimalIn / 2)) & Dec2Bin
        DecimalIn = Int(DecimalIn / 2)
    Loop
    If Not IsMissing(NumberOfBits) Then
       If Len(Dec2Bin) > NumberOfBits Then
          Dec2Bin = "Error - Number exceeds specified bit size"
       Else
          Dec2Bin = Right$(String$(NumberOfBits, _
                    "0") & Dec2Bin, NumberOfBits)
       End If
    End If
End Function

```
---
## Převod čísla na string
---
```
Dim cislo = 52
Dim s = Str(cislo);
```
--- 