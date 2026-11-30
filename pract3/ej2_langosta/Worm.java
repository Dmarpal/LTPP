import greenfoot.*;

/**
 * El gusano se mueve en horizontal y cambia el sentido al llegar a un margen
 */
public class Worm extends Actor {
    private int sentido; //1 derecha, -1 izquierda
    
    public Worm() {
        setImage("Worm.png");
        if(Greenfoot.getRandomNumber(2) == 0) {
            sentido = 1;
        }else {
            sentido = -1;
        }
    }
    
    public void act() {
        setLocation(getX() + sentido, getY());
        if (getX() <= 0 || getX() >= getWorld().getWidth() - 1) {
            sentido = -sentido;
        }
    }
}