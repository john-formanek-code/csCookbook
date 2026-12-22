Function Maximum(cisla() As Double) As Double
    Dim i As Long, nejvetsi As Double

    nejvetsi = cisla(LBound(cisla))
    For i = LBound(cisla) + 1 To UBound(cisla)
        If cisla(i) > nejvetsi Then nejvetsi = cisla(i)
    Next i

    Maximum = nejvetsi
End Function
