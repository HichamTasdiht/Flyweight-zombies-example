package com.game.flyweight;

public class Zombie {
    private final int id;
    private int x;
    private int y;
    private int health;
    private final ZombieType type;

    public Zombie(int id, int x, int y, ZombieType type) {
        if (type == null) {
            throw new IllegalArgumentException("ZombieType cannot be null");
        }
        this.id = id;
        this.x = x;
        this.y = y;
        this.type = type;
        this.health = type.maxHealth();
    }

    public int getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    public ZombieType getType() {
        return type;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }
        this.health = Math.max(0, this.health - damage);
    }

    public void render() {
        System.out.println("Zombie Id -> " + id);
        type.render(x, y, health);
    }
}