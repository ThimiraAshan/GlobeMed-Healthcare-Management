
package com.domain.composite;

import com.domain.strategy.AccessControlStrategy;
import java.util.ArrayList;
import java.util.List;


public class CompositeRole implements AccessControlStrategy{
    private final List<AccessControlStrategy> strategies = new ArrayList<>();

    public void addRole(AccessControlStrategy strategy) {
        strategies.add(strategy);
    }

    @Override
    public boolean canAccess(String feature) {
        return strategies.stream().anyMatch(s -> s.canAccess(feature));
    }
}
