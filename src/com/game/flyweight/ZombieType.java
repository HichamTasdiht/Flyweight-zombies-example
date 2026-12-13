package com.game.flyweight;

public record ZombieType(
        String name,
        String texture,
        String model,
        int maxHealth,
        int speed
) {
    public ZombieType {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Zombie type name cannot be blank");
        }
        if (maxHealth <= 0) {
            throw new IllegalArgumentException("maxHealth must be positive");
        }
        if (speed < 0) {
            throw new IllegalArgumentException("speed cannot be negative");
        }
    }

    public void render(int x, int y, int health) {
        System.out.println("[" + name +  "| tex=" + texture +
                        ", model= " + model + "], pos=(" + x + "," + y + "), hp=" +
                        health  + ", speed=" + speed);
    }
}