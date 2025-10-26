import greenfoot.*;

public class Pendukung extends Actor {
    private int speed = Greenfoot.getRandomNumber(3) + 1;

    public void act() {
        move(-speed);
        checkOutOfBounds();
    }

    private void checkOutOfBounds() {
        if (getX() <= 0) {
            getWorld().removeObject(this);
        }
    }
}
