Function JeVikend(ByVal d As Date) As Boolean
    JeVikend = Weekday(d, vbMonday) >= 6
End Function
