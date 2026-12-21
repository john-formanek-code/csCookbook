
---
```
<asp:Literal ID="ltlLogin" runat="server"></asp:Literal>
```
---
# Nepovedené přihlášení
---
```
using (SqlConnection connection = new SqlConnection(s))
{
    bool isLoggedIn = Security.PrihlaseniUzivatele(username, password,connection);
    if (isLoggedIn)
    {
        Response.Redirect("~/Index.aspx");
    }
    else
    {
        ltlError.Text = "Nespravne prihlasovaci udaje.";
    }
}
```
---
# Je nebo není přihlášen
---
```
 if(Security.JePrihlasen())
 {
     ltlLogin.Text = "<a href = \"Cart.aspx\" > Kosik </a>";
     ltlLogin.Text += "<a href = \"Logout.aspx\" > Odhlas se </a>";
 }
 else
 {
     ltlLogin.Text = "<a href = \"Login.aspx\" > Prihlas se </a>";
     ltlLogin.Text += "<br/>";
     ltlLogin.Text += "<a href = \"CreateAccount.aspx\" > Vytvor ucet se </a>";
 }
```
---