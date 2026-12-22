Function Znamenko(ByVal n As Double) As String
    If n > 0 Then
        Znamenko = "kladné"
    ElseIf n < 0 Then
        Znamenko = "záporné"
    Else
        Znamenko = "nula"
    End If
End Function
