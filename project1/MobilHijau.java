import greenfoot.*;

public class MobilHijau extends Pendukung {
    private int speed = Greenfoot.getRandomNumber(3) + 1;

    public void act() {
        super.act();
        move(speed);
        if (isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
}
