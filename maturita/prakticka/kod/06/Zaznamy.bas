Sub VypisZaky()
    Dim rs As DAO.Recordset, s As String

    Set rs = CurrentDb.OpenRecordset("ZACI")
    Do While Not rs.EOF
        s = s & rs!Jmeno & vbCrLf
        rs.MoveNext
    Loop
    rs.Close

    MsgBox s
End Sub
