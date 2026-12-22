Function BezDiakritiky(Text As String) As String
    Dim sDiak As String
    Dim sBez As String
    Dim i As Integer

    sDiak = "áčďéěíňóřšťúůýžÁČĎÉĚÍŇÓŘŠŤÚŮÝŽ"
    sBez = "acdeeinorstuuyzACDEEINORSTUUYZ"

    BezDiakritiky = Text

    For i = 1 To Len(sDiak)
        BezDiakritiky = Replace(BezDiakritiky, Mid(sDiak, i, 1), Mid(sBez, i, 1))
    Next i
End Function
