Ovládání Slideru a měnění barvy
```
Option Compare Database
Private Sub BLUE_Change()
    lbBLUE.Caption = BLUE.Value
    Tělo.BackColor = RGB(RED.Value, GREEN.Value, BLUE.Value)
End Sub

Private Sub Form_Load()
    Tělo.BackColor = RGB(RED.Value, GREEN.Value, BLUE.Value)
    txtRed.Value = RED.Value
End Sub

Private Sub GREEN_Change()
    lbGREEN.Caption = GREEN.Value
    Tělo.BackColor = RGB(RED.Value, GREEN.Value, BLUE.Value)
End Sub

Private Sub RED_Change()
  lbRED.Caption = RED.Value
  txtRed.Value = RED.Value
  Tělo.BackColor = RGB(RED.Value, GREEN.Value, BLUE.Value)
   
  If RED.Value < 120 Then
      lbRED.ForeColor = RGB(255, 255, 255)
      lbBLUE.ForeColor = RGB(255, 255, 255)
      lbGREEN.ForeColor = RGB(255, 255, 255)
  Else
      lbRED.ForeColor = RGB(0, 0, 0)
      lbBLUE.ForeColor = RGB(0, 0, 0)
      lbGREEN.ForeColor = RGB(0, 0, 0)
      
  End If
End Sub

Private Sub RED_Scroll()
  lbRED.Caption = RED.Value
  txtRed.Value = RED.Value
  Tělo.BackColor = RGB(RED.Value, GREEN.Value, BLUE.Value)
   
  If RED.Value < 120 Then
      lbRED.ForeColor = RGB(255, 255, 255)
      lbBLUE.ForeColor = RGB(255, 255, 255)
      lbGREEN.ForeColor = RGB(255, 255, 255)
  Else
      lbRED.ForeColor = RGB(0, 0, 0)
      lbBLUE.ForeColor = RGB(0, 0, 0)
      lbGREEN.ForeColor = RGB(0, 0, 0)
  End If
End Sub


Private Sub txtRed_AfterUpdate()
    If (txtRed.Value >= 0 And txtRed.Value < 256) Then
       RED.Value = txtRed.Value
    Else
        MsgBox "Hodnota mimo rozsah!!!!!"
    End If
End Sub

```