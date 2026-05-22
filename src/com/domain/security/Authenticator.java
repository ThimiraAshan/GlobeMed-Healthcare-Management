
package com.domain.security;


public interface Authenticator {
    boolean authenticate(String username, String password); 
}
