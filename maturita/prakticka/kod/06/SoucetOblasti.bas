Sub SoucetOblasti()
    Dim bunka As Range, soucet As Double

    For Each bunka In Worksheets("List1").Range("B2:B5")
        soucet = soucet + bunka.Value
    Next bunka
    Worksheets("List1").Range("B6").Value = soucet
End Sub
