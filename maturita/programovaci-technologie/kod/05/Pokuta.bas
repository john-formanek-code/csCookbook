Public Function Pokuta(pujceno As Date, vraceno As Date) As Currency
    Const LHUTA = 30          ' kolik dní může být kniha doma
    Const SAZBA = 2           ' Kč za každý den navíc
    Dim navic As Long
    navic = vraceno - pujceno - LHUTA
    If navic > 0 Then Pokuta = navic * SAZBA
End Function
