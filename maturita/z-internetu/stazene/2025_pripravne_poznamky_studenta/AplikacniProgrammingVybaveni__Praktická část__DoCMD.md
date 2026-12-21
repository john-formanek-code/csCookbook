
---
```
Private Sub tlProved_Click()
    Select Case VyberSeznam.Value
        Case "Otevri formulár - zmìna barev"
            DoCmd.OpenForm "Barvy", acNormal, , , acFormEdit, acDialog
        Case "Otevri formulár - tlacítka"
            DoCmd.OpenForm "Tlacítka", , , , acFormEdit, acDialog
        Case "Zavri tento formulár"
            DoCmd.Close
        Case "Zavri databázi"
            DoCmd.Quit
    End Select

End Sub

Private Sub VyberSeznam_Change()
    lblVyber.Caption = "Zvolená akce: " & VyberSeznam.Value
End Sub
```
---