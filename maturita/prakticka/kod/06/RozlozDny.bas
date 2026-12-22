Function RozlozDny(ByVal dny As Long) As String
    Dim roky As Long, tydny As Long

    roky = dny \ 365
    dny = dny Mod 365
    tydny = dny \ 7
    dny = dny Mod 7

    RozlozDny = roky & " r, " & tydny & " t, " & dny & " d"
End Function
