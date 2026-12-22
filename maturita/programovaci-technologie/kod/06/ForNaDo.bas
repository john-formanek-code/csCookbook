Function FaktorialFor(ByVal n As Long) As Double
    Dim i As Long, f As Double
    f = 1
    For i = 2 To n
        f = f * i
    Next i
    FaktorialFor = f
End Function

Function FaktorialDo(ByVal n As Long) As Double
    Dim i As Long, f As Double
    f = 1
    i = 2
    Do While i <= n
        f = f * i
        i = i + 1
    Loop
    FaktorialDo = f
End Function
