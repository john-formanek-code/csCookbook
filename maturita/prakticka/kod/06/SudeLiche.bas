Private Sub tlSude_Click()
    Dim cislo As Long

    If Not NactiCele(Me.txtCislo.Value, cislo) Then Exit Sub

    If cislo Mod 2 = 0 Then
        MsgBox "Číslo " & cislo & " je sudé."
    Else
        MsgBox "Číslo " & cislo & " je liché."
    End If
End Sub
