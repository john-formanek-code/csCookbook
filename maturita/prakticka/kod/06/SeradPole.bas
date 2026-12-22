Sub SeradPole(cisla() As Double)
    Dim i As Integer, j As Integer, pom As Double

    For i = UBound(cisla) - 1 To LBound(cisla) Step -1
        For j = LBound(cisla) To i
            If cisla(j) > cisla(j + 1) Then
                pom = cisla(j)
                cisla(j) = cisla(j + 1)
                cisla(j + 1) = pom
            End If
        Next j
    Next i
End Sub
