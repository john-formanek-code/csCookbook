Function NactiCele(ByVal vstup As Variant, ByRef cislo As Long) As Boolean
    Dim d As Double

    NactiCele = False
    If Not IsNumeric(vstup) Then
        MsgBox "Zadej celé číslo.", vbExclamation, "Chyba"
        Exit Function
    End If

    d = CDbl(vstup)
    If d <> Int(d) Or Abs(d) > 2147483647 Then
        MsgBox "Číslo musí být celé a ne příliš velké.", vbExclamation, "Chyba"
        Exit Function
    End If

    cislo = CLng(d)
    NactiCele = True
End Function
