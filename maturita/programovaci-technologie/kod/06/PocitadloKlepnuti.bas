Private Sub tlPocitej_Click()
    Static pocet As Integer
    pocet = pocet + 1
    lblPocet.Caption = "Klepnuto: " & pocet
End Sub
