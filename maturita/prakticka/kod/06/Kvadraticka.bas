Function Kvadraticka(ByVal a As Double, ByVal b As Double, _
                     ByVal c As Double) As String
    Dim d As Double

    If a = 0 Then
        If b <> 0 Then
            Kvadraticka = "lineární, x = " & -c / b
        ElseIf c = 0 Then
            Kvadraticka = "nekonečně mnoho řešení"
        Else
            Kvadraticka = "nemá řešení"
        End If
        Exit Function
    End If

    d = b ^ 2 - 4 * a * c
    If d < 0 Then
        Kvadraticka = "v reálných číslech nemá řešení"
    ElseIf d = 0 Then
        Kvadraticka = "x = " & -b / (2 * a)
    Else
        Kvadraticka = "x1 = " & (-b + Sqr(d)) / (2 * a) & _
                      ", x2 = " & (-b - Sqr(d)) / (2 * a)
    End If
End Function
