Function ExistujeTabulka(ByVal nazev As String) As Boolean
    Dim db As Database, td As TableDef

    ExistujeTabulka = False
    Set db = CurrentDb
    For Each td In db.TableDefs
        If td.Name = nazev Then
            ExistujeTabulka = True
            Exit Function
        End If
    Next td
End Function
