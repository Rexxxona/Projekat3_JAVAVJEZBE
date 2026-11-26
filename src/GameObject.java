//Lidija Vujovic 24/037
//Relja Djurovic 24/005

public abstract class GameObject {
    private int x;
    private int y;
    private Collidable kolajder;

    public GameObject(int x, int y, Collidable kolajder) {
        if (kolajder == null) {
            throw new IllegalArgumentException("Kolajder ne smije biti null!");
        }
        this.x = x;
        this.y = y;
        this.kolajder = kolajder;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Collidable getKolajder() {
        return kolajder;
    }

    public void setKolajder(Collidable kolajder) {
        if (kolajder == null) {
            throw new IllegalArgumentException("Kolajder ne smije biti null!");
        }
        this.kolajder = kolajder;
    }

    public abstract String getDisplayName();

    public boolean intersects(GameObject other) {
        return this.kolajder.intersects(other.getKolajder());
    }

    @Override
    public String toString() {
        return getDisplayName() + " @ (" + x + "," + y + ") " + kolajder.toString();
    }
}
