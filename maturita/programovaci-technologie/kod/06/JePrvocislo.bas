Function JePrvocislo(ByVal n As Long) As Boolean
    Dim d As Long

    JePrvocislo = False
    If n < 2 Then Exit Function

    For d = 2 To Int(Sqr(n))
        If n Mod d = 0 Then Exit Function
    Next d

    JePrvocislo = True
End Function
