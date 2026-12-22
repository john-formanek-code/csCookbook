Private Sub tlPridat_Click()
    Dim ws As Worksheet, r As Long

    If Trim(txtNazev.Value) = "" Then
        MsgBox "Vyplň název.", vbExclamation
        txtNazev.SetFocus
        Exit Sub
    End If
    If Not IsNumeric(txtDelka.Value) Then
        MsgBox "Délka musí být číslo.", vbExclamation
        txtDelka.SetFocus
        Exit Sub
    End If

    Set ws = Worksheets("Data")
    r = ws.Cells(ws.Rows.Count, 1).End(xlUp).Row + 1
    ws.Cells(r, 1).Value = txtNazev.Value
    ws.Cells(r, 2).Value = cmbObdobi.Value
    ws.Cells(r, 3).Value = CDbl(txtDelka.Value)

    txtNazev.Value = ""
    txtDelka.Value = ""
    txtNazev.SetFocus
End Sub
