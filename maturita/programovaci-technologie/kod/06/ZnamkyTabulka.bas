Option Explicit
Const PRVNI_RADEK = 2

Sub DoplnZnamky()
    Dim ws As Worksheet, hodnota As Variant
    Dim radek As Long, posledni As Long

    Set ws = Worksheets("Test")
    posledni = ws.Cells(ws.Rows.Count, 1).End(xlUp).Row

    For radek = PRVNI_RADEK To posledni
        hodnota = ws.Cells(radek, 2).Value
        If IsEmpty(hodnota) Or Not IsNumeric(hodnota) Then
            ws.Cells(radek, 3).Value = "chybí body"
        Else
            ws.Cells(radek, 3).Value = Znamka(hodnota)
        End If
    Next radek
End Sub
