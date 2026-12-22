Sub Zdvojnasob(ByVal a As Integer, ByRef b As Integer)
    a = a * 2
    b = b * 2
End Sub

Sub ZkouskaPredani()
    Dim x As Integer, y As Integer
    x = 5
    y = 5
    Zdvojnasob x, y
    MsgBox x & " a " & y
End Sub
