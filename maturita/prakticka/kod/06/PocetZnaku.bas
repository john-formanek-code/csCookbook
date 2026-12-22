Function PocetZnaku(ByVal veta As String, ByVal znak As String) As Long
    Dim i As Long, pocet As Long

    For i = 1 To Len(veta)
        If LCase(Mid(veta, i, 1)) = LCase(znak) Then
            pocet = pocet + 1
        End If
    Next i

    PocetZnaku = pocet
End Function
