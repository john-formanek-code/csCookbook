Private Sub tlPodil_Click()
    Dim a As Double, b As Double

    On Error GoTo Chyba
    a = CDbl(txtA.Value)
    b = CDbl(txtB.Value)
    MsgBox "Podíl je " & a / b
    Exit Sub

Chyba:
    Select Case Err.Number
        Case 6, 11
            MsgBox "Nulou dělit nejde.", vbExclamation
        Case 13, 94
            MsgBox "Do obou polí napiš číslo.", vbExclamation
        Case Else
            MsgBox "Chyba " & Err.Number & ": " & Err.Description
    End Select
End Sub
