import greenfoot.*;

public class Ambulance extends Actor {
    private int score = 0;

    public void act() {
        handleMovement();
        handleCollision();
        showScore();
    }

    private void handleMovement() {
        if (Greenfoot.isKeyDown("up")) {
            setLocation(getX(), getY() - 2);
        }
        if (Greenfoot.isKeyDown("down")) {
            setLocation(getX(), getY() + 2);
        }
        if (Greenfoot.isKeyDown("left")) {
            setLocation(getX() - 2, getY());
        }
        if (Greenfoot.isKeyDown("right")) {
            setLocation(getX() + 2, getY());
        }
    }

    private void handleCollision() {
        if (isTouching(MobilBiru.class) || isTouching(MobilHijau.class)) {
            Greenfoot.playSound("blast.wav");
            Greenfoot.stop();
        }
        if (isTouching(Koin.class)) {
            removeTouching(Koin.class);
            score += 50;
            Greenfoot.playSound("hit.wav");
        }
    }

    private void showScore() {
        getWorld().showText("Score: " + score, 70, 30);
    }
}
