package com.game.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int HORDE_SIZE = 10000;
    private static final String[] SPAWN_TYPES = {"Normal", "Runner", "Tank"};

    public static void main(String[] args) {
        List<Zombie> horde = new ArrayList<>(HORDE_SIZE);

        for (int i = 0; i < HORDE_SIZE; i++) {
            String typeName = SPAWN_TYPES[i % SPAWN_TYPES.length];
            ZombieType sharedType = ZombieFactory.getType(typeName);
            horde.add(new Zombie(i, i * 2, i, sharedType));
        }

        Zombie firstNormal = horde.get(0);
        Zombie fourthNormal = horde.get(3);

        firstNormal.takeDamage(40);
        firstNormal.move(5, -2);

        boolean sameTypeInstance = firstNormal.getType() == fourthNormal.getType();

        System.out.println("Spawned zombies : " + horde.size());
        System.out.println("Cached types    : " + ZombieFactory.count() + " " + ZombieFactory.cachedTypes());
        System.out.println("Same instance   : " + sameTypeInstance);
        System.out.println("Zombie #0 HP    : " + firstNormal.getHealth() + " (max " + firstNormal.getType().maxHealth() + ")");
        System.out.println("Zombie #3 HP    : " + fourthNormal.getHealth() + " (max " + fourthNormal.getType().maxHealth() + ")");

        firstNormal.render();
        fourthNormal.render();

        if (!sameTypeInstance
                || ZombieFactory.count() != 3
                || firstNormal.getHealth() != 60
                || fourthNormal.getHealth() != 100) {
            throw new AssertionError("Flyweight verification failed!");
        }

    }
}