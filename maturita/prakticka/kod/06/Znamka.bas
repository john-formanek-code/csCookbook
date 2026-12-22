Function Znamka(ByVal body As Integer) As String
    Select Case body
        Case Is >= 90
            Znamka = "výborný"
        Case 75 To 89
            Znamka = "chvalitebný"
        Case 50 To 74
            Znamka = "dobrý"
        Case Else
            Znamka = "nedostatečný"
    End Select
End Function
