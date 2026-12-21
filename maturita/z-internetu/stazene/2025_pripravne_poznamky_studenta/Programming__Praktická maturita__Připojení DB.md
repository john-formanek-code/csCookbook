
---
```
 string connectionString = ConfigurationManager.ConnectionStrings["Dejtabejs"].ConnectionString;

//Vytvoření připojení
using (SqlConnection connection = new SqlConnection(connectionString))
{
    connection.Open();

    //Vytvoření SQL dotazu
    string query =
        "SELECT * " +
        "FROM users u " +
        "WHERE u.age = @ageParam";
    SqlCommand dotaz = new SqlCommand(query, connection);

    dotaz.Parameters.AddWithValue("@ageParam", 25);

    //Vytvoření čtečky dat
    SqlDataReader reader = dotaz.ExecuteReader();

    //Přečte všechny řádky
    while (reader.Read())
    {
        //Čtení dat
        string username = reader["username"].ToString();
        string heslo = reader["heslo"].ToString();
    }
}
```
---
## Plnění tabulky
---
```
{
    SqlDataReader vysledek = dotaz.ExecuteReader();
    //Zajistí přečtení všech řádků
    while (vysledek.Read())
	{
	    TableRow tr = new TableRow();
	    string id = vysledek["puj_knihy_id"].ToString();
	
	    TableCell tc_nazev = new TableCell();
	    tc_nazev.Text=vysledek["puj_knihy_nazev"].ToString();
	    tr.Cells.Add(tc_nazev);
	    
	    TableCell tc_autor = new TableCell();
	    tc_autor.Text=vysledek["puj_knihy_autor"].ToString();
	    tr.Cells.Add(tc_autor);
	
	    TableCell tc_zanr = new TableCell();
	    tc_zanr.Text = vysledek["puj_knihy_zanr"].ToString();
	    tr.Cells.Add(tc_zanr);
	
	    TableCell tc_pocet = new TableCell();
	    tc_pocet.Text = vysledek["puj_knihy_pocet"].ToString();
	    tr.Cells.Add(tc_pocet);
	
	    TableCell tc_stav = new TableCell();
	    tc_stav.Text = "Musis se prihlasit";
	    tr.Cells.Add(tc_stav);

		HYPERLINK
		HyperLink link = new HyperLink();
		link.NavigateUrl = $"~/RemoveFromCart.aspx?id={idZbozi}";
		link.Text = "Odebrat z kosiku";
		
		TableCell cell = new TableCell();
		cell.Controls.Add(link);		
		tbl_knihy.Cells.Add(cell);

	    tbl_knihy.Rows.Add(tr);
	}
}
```
---