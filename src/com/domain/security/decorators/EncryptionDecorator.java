
package com.domain.security.decorators;

import com.domain.security.Authenticator;
import java.security.MessageDigest;

public class EncryptionDecorator extends AuthenticatorDecorator{
     public EncryptionDecorator(Authenticator authenticator) {
        super(authenticator);
    }

    @Override
    public boolean authenticate(String username, String password) {
        String encryptedPassword = encrypt(password);
        return super.authenticate(username, encryptedPassword);
    }

    private String encrypt(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return password; 
        }
    }
}
