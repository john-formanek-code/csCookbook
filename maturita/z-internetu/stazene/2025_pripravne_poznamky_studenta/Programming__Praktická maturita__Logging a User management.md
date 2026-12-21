
---
```
 public static bool JePrihlasen()
 {
     return HttpContext.Current.Session[HttpContext.Current.Session.SessionID] != null;
 }
 public static bool OdhlaseniUzivatele()
 {
     if (JePrihlasen())
     {
         HttpContext.Current.Session.Contents.Remove(HttpContext.Current.Session.SessionID);
         return true;
     }        
     return false;            
 }
 public static bool PrihlaseniUzivatele(string username, string heslo, SqlConnection sqlCon)
 {
     heslo =md5(heslo);
     SqlCommand dotaz = new SqlCommand("select count(*) from uziv where uziv_login=@l and uziv_heslo=@h", sqlCon);
     dotaz.Parameters.AddWithValue("@l", username);
     dotaz.Parameters.AddWithValue("@h", heslo);
     sqlCon.Open();
     int pocet = (int)dotaz.ExecuteScalar();
     sqlCon.Close();

     if (pocet == 1)
     {
         dotaz = new SqlCommand("select uziv_id from uziv where uziv_login=@l and uziv_heslo=@h", sqlCon);
         dotaz.Parameters.AddWithValue("@l", username);
         dotaz.Parameters.AddWithValue("@h", heslo);
         sqlCon.Open();
         int id = (int)dotaz.ExecuteScalar();
         sqlCon.Close();
         HttpContext.Current.Session[HttpContext.Current.Session.SessionID] = id;
         return true;
     }
     
     return false;            
 }
```
---
