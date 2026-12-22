Sub SoucinMatic(a() As Double, b() As Double, c() As Double)
    Dim i As Integer, j As Integer, k As Integer

    ReDim c(1 To UBound(a, 1), 1 To UBound(b, 2))
    For i = 1 To UBound(a, 1)
        For j = 1 To UBound(b, 2)
            For k = 1 To UBound(a, 2)
                c(i, j) = c(i, j) + a(i, k) * b(k, j)
            Next k
        Next j
    Next i
End Sub
