
package com.domain.strategy;


public class NurseStrategy implements AccessControlStrategy {

     @Override
    public boolean canAccess(String feature) {
        return feature.equals("VitalsManage");
    }
}
