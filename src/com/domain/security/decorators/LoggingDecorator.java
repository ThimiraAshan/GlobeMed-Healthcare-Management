
package com.domain.security.decorators;

import com.domain.dbconnection.DB;
import com.domain.security.Authenticator;
import java.sql.ResultSet;

public class LoggingDecorator extends AuthenticatorDecorator{
    public LoggingDecorator(Authenticator authenticator) {
        super(authenticator);
    }

    @Override
    public boolean authenticate(String username, String password) {
        boolean result = super.authenticate(username, password);

        if (result) {
            logAction(username);
        }
        return result;
    }

    private void logAction(String username) {
        try {
            String findUser = "SELECT id FROM user WHERE UserName='" + username + "'";
            ResultSet rs = DB.Execute(findUser);
            if (rs.next()) {
                int userId = rs.getInt("id");

                String insert = "INSERT INTO audit_log (action, timestamp, user_id) " +
                                "VALUES ('User Login', NOW(), " + userId + ")";
                DB.Execute(insert);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
