Function CenaSDph(ByVal kusu As Long, ByVal cenaKus As Currency, _
                  ByVal sazba As Double) As Currency
    CenaSDph = kusu * cenaKus * (1 + sazba / 100)
End Function
