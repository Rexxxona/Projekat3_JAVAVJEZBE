//Lidija Vujovic 24/037
//Relja Djurovic 24/005

public interface Collidable {
    int getX();
    int getY();
    int getWidth();
    int getHeight();
    boolean intersects(Collidable other);
}
