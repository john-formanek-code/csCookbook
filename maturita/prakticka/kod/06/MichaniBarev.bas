Private Sub ZmenBarvu()
    lblCervena.Caption = posCervena.Value
    lblZelena.Caption = posZelena.Value
    lblModra.Caption = posModra.Value
    Me.Tělo.BackColor = RGB(posCervena.Value, posZelena.Value, posModra.Value)
End Sub

Private Sub posCervena_Change()
    ZmenBarvu
End Sub
