Function CifernySoucet(ByVal n As Long) As Long
    Dim soucet As Long

    n = Abs(n)
    soucet = 0
    Do While n > 0
        soucet = soucet + n Mod 10
        n = n \ 10
    Loop

    CifernySoucet = soucet
End Function
