
package com.domain.security.decorators;

import com.domain.security.Authenticator;

public abstract class AuthenticatorDecorator implements Authenticator{
    protected Authenticator wrappedAuthenticator;

    public AuthenticatorDecorator(Authenticator authenticator) {
        this.wrappedAuthenticator = authenticator;
    }

    @Override
    public boolean authenticate(String username, String password) {
        return wrappedAuthenticator.authenticate(username, password);
    }
}
