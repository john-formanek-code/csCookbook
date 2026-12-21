# Header
---
```
Dim radky1, sloupce1, radky2, sloupce2, a, b, c, d As Integer
Dim retezec1, retezec2, retezec As String
Dim pole1(100, 100) As Integer
Dim pole2(100, 100) As Integer
Dim pole3(100, 100) As Integer
Dim vysl(100, 100) As Integer
```
---
# Vytvoř matice
---
```
Private Sub vytvorenimatice_Click()

    retezec1 = ""
    radky1 = txt1r.Value
    sloupce1 = txt1s.Value
    For a = 0 To radky1 - 1
	    For b = 0 To sloupce1 - 1
	        pole1(a, b) = 0
	    Next b
    Next a
    
    Randomize Timer
    
    vysledek1.Caption = retezec1
    vysledek1.Visible = True
    
    
    For a = 0 To radky1 - 1
	    For b = 0 To sloupce1 - 1
	        pole1(a, b) = Rnd * 100
	        sp = 7 - Len(Str(pole1(a, b)))
	        retezec1 = retezec1 & Space(sp) & pole1(a, b)
	        vysledek1.Caption = retezec1
	    Next b
        retezec1 = retezec1 + vbCrLf
        vysledek1.Caption = retezec1
    Next a
    
    txt2r.Value = txt1r.Value
    txt2s.Value = txt1s.Value
    Pøíkaz31.SetFocus
                       
End Sub
```
---
# Vynásob matici číslem
---
```
Private Sub Vynásob_Click()
    Dim x As Integer
    retezec3 = ""
    
    x = InputBox("Zadej èíslo k násobení")
    
    Vysl_soucin.Caption = retezec3
    Vysl_soucin.Visible = True
    
    For a = 0 To radky1 - 1
		For b = 0 To sloupce1 - 1
			pole1(a, b) = x * pole1(a, b)
			sp = 7 - Len(Str(pole1(a, b)))
			retezec3 = retezec3 & Space(sp) & pole1(a, b)
			Vysl_soucin.Caption = retezec3
		Next b
        retezec3 = retezec3 + Chr(13) + Chr(10)      'vbcrlf
        Vysl_soucin.Caption = retezec3
    Next a
    
End Sub
```
---
# Transformuj matici
---
```
Private Sub Transform_Click()
    retezec3 = ""
    
    Vysl_soucin.Caption = retezec3
    Vysl_soucin.Visible = True
    
    For a = 0 To radky1 - 1
	    For b = 0 To sloupce1 - 1
	        pole3(b, a) = pole1(a, b)
	    Next b
    Next a
    For a = 0 To sloupce1 - 1
	    For b = 0 To radky1 - 1
	        sp = 7 - Len(Str(pole3(a, b)))
	        retezec3 = retezec3 & Space(sp) & pole3(a, b)
	        Vysl_soucin.Caption = retezec3
	    Next b
        retezec3 = retezec3 + Chr(13) + Chr(10)
        Vysl_soucin.Caption = retezec3
    Next a

End Sub
```
---
# Sečti matice
---
```
    retezec = ""
    vysledek.Caption = retezec
    vysledek.Visible = True
    For a = 0 To radky1 - 1
	    For b = 0 To sloupce1 - 1
	        vysl(a, b) = pole1(a, b) + pole2(a, b)
	        sp = 7 - Len(Str(vysl(a, b)))
	        retezec = retezec & Space(sp) & vysl(a, b)
			vysledek.Caption = retezec
		Next b
        retezec = retezec + Chr(13) + Chr(10)
        vysledek.Caption = retezec
    Next a
```
---
