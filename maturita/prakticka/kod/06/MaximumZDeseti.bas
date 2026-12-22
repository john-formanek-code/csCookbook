Private Sub tlMaximum_Click()
    Dim cisla(1 To 10) As Double
    Dim vstup As String, i As Integer, nej As Double

    For i = 1 To 10
        Do
            vstup = InputBox("Zadej " & i & ". číslo:", "Čísla")
            If vstup = "" Then Exit Sub
        Loop Until IsNumeric(vstup)
        cisla(i) = CDbl(vstup)
    Next i

    nej = cisla(1)
    For i = 2 To 10
        If cisla(i) > nej Then nej = cisla(i)
    Next i

    MsgBox "Největší číslo je " & nej
End Sub
