package com.game.flyweight;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class ZombieFactory {
    private static final Map<String, ZombieType> CACHE = new HashMap<>();

    private ZombieFactory() {
        // Utility / factory class
    }

    public static ZombieType getType(String name) {
        return CACHE.computeIfAbsent(name, key -> switch (key) {
            case "Normal" -> new ZombieType(key, "normal.png", "normal.obj", 100, 5);
            case "Runner" -> new ZombieType(key, "runner.png", "runner.obj", 75, 10);
            case "Tank"   -> new ZombieType(key, "tank.png",   "tank.obj",   300, 2);
            default -> throw new IllegalArgumentException("Unknown zombie type: " + key);
        });
    }

    public static int count() {
        return CACHE.size();
    }

    public static Set<String> cachedTypes() {
        return Set.copyOf(CACHE.keySet());
    }
}