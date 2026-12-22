Function NahodneCele(ByVal od As Long, ByVal az As Long) As Long
    NahodneCele = Int((az - od + 1) * Rnd + od)
End Function
