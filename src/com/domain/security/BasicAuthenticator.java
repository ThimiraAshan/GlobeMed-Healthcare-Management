
package com.domain.security;
import com.domain.dbconnection.DB;
import java.sql.ResultSet;

public class BasicAuthenticator implements Authenticator{
    @Override
    public boolean authenticate(String username, String password) {
        try {
            String query = "SELECT * FROM user WHERE UserName='" + username 
                         + "' AND Password='" + password + "'";
            ResultSet rs = DB.Execute(query);
            return rs.next(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
