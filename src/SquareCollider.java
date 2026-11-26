//Lidija Vujovic 24/037
//Relja Djurovic 24/005

public class SquareCollider implements Collidable {
    private int x;
    private int y;
    private int sirina;

    public SquareCollider(int x, int y, int sirina) {
        if (sirina <= 0) {
            throw new IllegalArgumentException("Sirina kvadrata mora biti veca od nule!");
        }
        this.x = x;
        this.y = y;
        this.sirina = sirina;
    }

    @Override
    public int getX() {
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public int getWidth() {
        return sirina;
    }

    @Override
    public int getHeight() {
        return sirina;
    }

    @Override
    public boolean intersects(Collidable other) {
        return (this.x < other.getX() + other.getWidth() &&
                this.x + this.sirina > other.getX() &&
                this.y < other.getY() + other.getHeight() &&
                this.y + this.sirina > other.getY());
    }

    @Override
    public String toString() {
        return sirina + "x" + sirina;
    }
}
