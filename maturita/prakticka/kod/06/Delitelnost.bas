Private Sub tlDelitelnost_Click()
    Dim cislo As Long, delitel As Long

    If Not NactiCele(Me.txtCislo.Value, cislo) Then Exit Sub
    If Not NactiCele(InputBox("Zadej dělitele:"), delitel) Then Exit Sub

    If delitel = 0 Then
        MsgBox "Nulou dělit nejde.", vbExclamation
    ElseIf cislo Mod delitel = 0 Then
        MsgBox cislo & " je dělitelné číslem " & delitel & "."
    Else
        MsgBox "Není dělitelné, zbytek je " & cislo Mod delitel & "."
    End If
End Sub
