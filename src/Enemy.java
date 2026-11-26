//Lidija Vujovic 24/037
//Relja Djurovic 24/005

public class Enemy extends GameObject implements Attacker {
    private String type;
    private int damage;
    private int health;

    public Enemy(String type, int x, int y, int width, int height, int damage, int health) {
        super(x, y, new RectangleCollider(x, y, width, height));
        setType(type);
        setDamage(damage);
        setHealth(health);
    }

    public Enemy(String type, int x, int y, Collidable kolajder, int damage, int health) {
        super(x, y, kolajder);
        setType(type);
        setDamage(damage);
        setHealth(health);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Tip neprijatelja ne smije biti prazan!");
        }
        this.type = type.trim();
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        if (damage < 0 || damage > 100) {
            throw new IllegalArgumentException("Damage mora biti u opsegu 0-100!");
        }
        this.damage = damage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health mora biti u opsegu 0-100!");
        }
        this.health = health;
    }

    @Override
    public int izracunajStetu() {
        return damage;
    }

    @Override
    public String getDisplayName() {
        return type;
    }

    @Override
    public String toString() {
        return "Enemy[" + type + "] @ (" + getX() + "," + getY() + ") " + getKolajder().toString() + " DMG=" + damage + " HP=" + health;
    }
}

class MeleeEnemy extends Enemy {
    public MeleeEnemy(String type, int x, int y, int width, int height, int damage, int health) {
        super(type, x, y, width, height, damage, health);
    }

    public MeleeEnemy(String type, int x, int y, Collidable kolajder, int damage, int health) {
        super(type, x, y, kolajder, damage, health);
    }

    @Override
    public int izracunajStetu() {
        return getDamage();
    }

    @Override
    public String toString() {
        return "MeleeEnemy[" + getType() + "] @ (" + getX() + "," + getY() + ") DMG=" + getDamage() + " HP=" + getHealth();
    }
}

class BossEnemy extends Enemy {
    public BossEnemy(String type, int x, int y, int width, int height, int damage, int health) {
        super(type, x, y, width, height, damage, health);
    }

    public BossEnemy(String type, int x, int y, Collidable kolajder, int damage, int health) {
        super(type, x, y, kolajder, damage, health);
    }

    // boss udara duplo jace
    @Override
    public int izracunajStetu() {
        return getDamage() * 2;
    }

    @Override
    public String toString() {
        return "BossEnemy[" + getType() + "] @ (" + getX() + "," + getY() + ") DMG=" + getDamage() + "x2 HP=" + getHealth();
    }
}
