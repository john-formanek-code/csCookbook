Sub VyhodnotBody()
    Dim ws As Worksheet, posledni As Long, r As Long

    Set ws = Worksheets("List1")
    posledni = ws.Cells(ws.Rows.Count, 1).End(xlUp).Row

    For r = 2 To posledni
        If ws.Cells(r, 2).Value >= 50 Then
            ws.Cells(r, 3).Value = "prospěl"
        Else
            ws.Cells(r, 3).Value = "neprospěl"
        End If
    Next r
End Sub
