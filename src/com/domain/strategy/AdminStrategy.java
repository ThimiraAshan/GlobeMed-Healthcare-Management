
package com.domain.strategy;


public class AdminStrategy implements AccessControlStrategy {

    @Override
    public boolean canAccess(String feature) {
        return true;
    }
}
