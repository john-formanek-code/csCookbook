Sub CtyriCykly()
    Dim n As Integer, i As Integer, s As String
    n = 3

    s = "For:"
    For i = 1 To n
        s = s & " " & i
    Next i

    s = s & vbCrLf & "Do While:"
    i = 1
    Do While i <= n
        s = s & " " & i
        i = i + 1
    Loop

    s = s & vbCrLf & "Do Until:"
    i = 1
    Do Until i > n
        s = s & " " & i
        i = i + 1
    Loop

    s = s & vbCrLf & "Do ... Loop While:"
    i = 1
    Do
        s = s & " " & i
        i = i + 1
    Loop While i <= n

    MsgBox s
End Sub
