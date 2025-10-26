import greenfoot.*;

public class MyWorld extends World {

    public MyWorld() {    
        super(400, 600, 1); 
        prepare();
    }
    
    private void prepare() {
        Ambulance ambulance = new Ambulance();
        addObject(ambulance, 200, 500);
    }

    public void act() {
        spawnObjects();
    }

    private void spawnObjects() {
        // Tambahkan MobilBiru secara acak
        if (Greenfoot.getRandomNumber(200) < 1) {
            addObject(new MobilBiru(), Greenfoot.getRandomNumber(getWidth()), 0);
        }
        // Tambahkan MobilHijau secara acak
        if (Greenfoot.getRandomNumber(200) < 1) {
            addObject(new MobilHijau(), Greenfoot.getRandomNumber(getWidth()), 0);
        }
        // Tambahkan Koin secara acak dengan muncul dari atas
        if (Greenfoot.getRandomNumber(200) < 1) {
            addObject(new Koin(), Greenfoot.getRandomNumber(getWidth()), 0);
        }
    }
}
