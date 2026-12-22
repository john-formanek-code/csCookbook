Function VypisMatice(m() As Double) As String
    Dim i As Integer, j As Integer, s As String

    For i = LBound(m, 1) To UBound(m, 1)
        For j = LBound(m, 2) To UBound(m, 2)
            s = s & m(i, j) & vbTab
        Next j
        s = s & vbCrLf
    Next i
    VypisMatice = s
End Function
