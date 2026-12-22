Function Vypocti(ByVal a As Double, ByVal b As Double, _
                 ByVal operace As String) As Double
    Select Case operace
        Case "+"
            Vypocti = a + b
        Case "-"
            Vypocti = a - b
        Case "*"
            Vypocti = a * b
        Case "/"
            Vypocti = a / b
    End Select
End Function
