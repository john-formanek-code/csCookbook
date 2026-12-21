
# Kvadratická rovnice
- Tlačítko vypočítat
---
```
Private Sub cmdVypocitat_Click()
	Dim rovnice As String, x1 As Double, x2 As Double, diskriminant As Integer
	On Error GoTo chyba

    If fldA.Value <> 0 Then
        diskriminant = fldB.Value * fldB.Value - 4 * fldA.Value * fldC.Value
        If diskriminant = 0 Then
            x1 = -fldB.Value / (2 * fldA.Value)
            MsgBox (x1)
        ElseIf diskriminant > 0 Then
            x1 = (-fldB.Value - Sqr(diskriminant)) / (2 * fldA.Value)
            x2 = (-fldB.Value + Sqr(diskriminant)) / (2 * fldA.Value)
            MsgBox Format(x1, "0.00")
            MsgBox x2
        Else
            MsgBox "Rovnice nema reseni"
        End If
    Else
        MsgBox "Poèítám lineární rovnici"
        If fldB.Value = 0 Then
            If fldC.Value = 0 Then
                MsgBox "Nekoneènì mnoho øešení"
            Else
                MsgBox "Nemá øešení"
            End If
        Else
            x1 = fldC.Value / fldB.Value
            MsgBox x1
        End If
    End If
    
    Exit Sub
chyba:
    MsgBox "Vloudila se chybièka!!!!!!"

End Sub
```
---
- Každý textbox pro text. V kódu to je 3x 
---
```
Private Sub fldC_Exit(Cancel As Integer)
    If fldA.Value <> 0 Then
        rovnice = rovnice + fldA.Value + "x^2"
    End If
    If fldB.Value <> 0 Then
        If fldB.Value > 0 Then rovnice = rovnice + "+"
        rovnice = rovnice + fldB.Value + "x"
    End If
    If fldC.Value <> 0 Then
        If fldC.Value > 0 Then rovnice = rovnice + "+"
        rovnice = rovnice + fldC.Value
    End If
    rovnice = rovnice + "=0"
    lblRovnice.Caption = rovnice

End Sub
```
---
# Komplexní čísla
---
```
Dim Soucet As Long, pom As String, aKc As Integer, bKc As Integer, m1 As Integer, m2 As Integer
Dim z As Double

Private Sub Form_Load()
    txtI1.Value = Null
    txtR1.Value = Null
    txtKC1.Value = Null
    txtI2.Value = Null
    txtR2.Value = Null
    txtKC2.Value = Null
    txtSoucet.Value = Null
    txtMoc.Value = Null
    txtAbs.Value = Null
End Sub

Private Sub tllAbs_Click()
    z = Sqr(txtI1.Value * txtI1.Value + txtR1.Value * txtR1.Value)
    txtAbs.Value = z
End Sub

Private Sub tlMoc_Click()
    m1 = txtR1.Value * txtR1.Value + txtI1.Value * txtI1.Value * -1
    m2 = 2 * txtR1.Value * txtI1.Value
    txtMoc.Value = m1 & " + " & m2 & "i"
End Sub

Private Sub tlSmaz_Click()
    
    txtI1.Value = Null
    txtR1.Value = Null
    txtKC1.Value = Null
    txtI2.Value = Null
    txtR2.Value = Null
    txtKC2.Value = Null
    txtSoucet.Value = Null
    txtMoc.Value = Null
    txtAbs.Value = Null
    txtI1.SetFocus    
End Sub

Private Sub txtI1_Exit(Cancel As Integer)
    txtKC1.Value = "(" & txtR1.Value & "+" & txtI1.Value & "i)"
End Sub

Private Sub txtI2_Exit(Cancel As Integer)
    txtKC2.Value = "(" & txtR2.Value & "+" & txtI2.Value & "i)"
End Sub

Private Sub tlSoucet_Click()
    aKc = 0 + txtR1.Value + txtR2.Value
    bKc = 0 + txtI1.Value + txtI2.Value
    txtSoucet.Value = "(" & aKc & "+" & bKc & "i)"
End Sub
```
---