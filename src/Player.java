//Lidija Vujovic 24/037
//Relja Djurovic 24/005

public class Player extends GameObject {
    private String name;
    private int health;

    public Player(String name, int x, int y, int width, int height, int health) {
        super(x, y, new RectangleCollider(x, y, width, height));
        setName(name);
        setHealth(health);
    }

    public Player(String name, int x, int y, Collidable kolajder, int health) {
        super(x, y, kolajder);
        setName(name);
        setHealth(health);
    }

    public static String formatirajTekst(String s) {
        String[] rijeci = s.trim().split("\\s+");
        String rezultat = "";

        for (String rijec : rijeci) {
            String prvoSlovo = rijec.substring(0, 1).toUpperCase();
            String ostatak = rijec.substring(1).toLowerCase();
            rezultat = rezultat + prvoSlovo + ostatak + " ";
        }

        return rezultat.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime igraca ne smije biti prazno!");
        }
        this.name = formatirajTekst(name);
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        // mora biti izmedju 0 i 100
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health mora biti u opsegu 0-100!");
        }
        this.health = health;
    }

    @Override
    public String getDisplayName() {
        return name;
    }

    @Override
    public String toString() {
        return "Player[" + name + "] @ (" + getX() + "," + getY() + ") " + getKolajder().toString() + " HP=" + health;
    }
}
