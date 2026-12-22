' standardní modul
Sub ZkouskaZaka()
    Dim z As Zak
    Set z = New Zak
    z.Jmeno = "Eva"
    z.Body = 72
    If z.Prospel() Then MsgBox z.Jmeno & " má zápočet"
End Sub
