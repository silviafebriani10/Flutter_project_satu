import greenfoot.*;

public class Koin extends Pendukung {
    private int speed = 1;

    public void act() {
        setLocation(getX(), getY() + speed);
        checkOutOfBounds();
    }

    private void checkOutOfBounds() {
        if (getY() >= getWorld().getHeight() - 1) {
            getWorld().removeObject(this);
        }
    }
}
