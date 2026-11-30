import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * La langosta se mueve al azar y come gusanos. 
 * Si pilla al cangrejo, se lo come y gana la partida
 */
public class Lobster extends Actor {

    private int numOfWorms = 0; //Gusanos comidos
    
    public Lobster() {
        setImage("Lobster.png");
    }
    
    public void act() {
        moverAlAzar(); 
        comerGusano(); 
        comerCangrejo(); 
    }
    
    //Mov. aleatorio, prob. del 10% de girar y media vuelta en un borde
    
    private void moverAlAzar() {
        move(4); 
        if (Greenfoot.getRandomNumber(100) < 10) {
            turn(Greenfoot.getRandomNumber(90) - 45);
        }
        if (getX() <= 5 || getX() >= getWorld().getWidth() -5) {
            turn(180);
        }
        if (getY() <= 5 || getY() >= getWorld().getWidth() -5) {
            turn(180);
        }
    }
    
    private void comerGusano() {
        Worm worm = (Worm) getOneObjectAtOffset(0, 0, Worm.class);
        if (worm != null) {
            numOfWorms++;
            getWorld().removeObject(worm);
            Greenfoot.playSound("eating.wav");
        }
    }
    
    private void comerCangrejo() {
        Crab crab = (Crab) getOneIntersectingObject(Crab.class);
        if (crab != null) {
            CrabWorld mundo = (CrabWorld) getWorld(); 
            mundo.removeObject(crab);
            try {
                Greenfoot.playSound("langosta.wav");
            } catch (Exception e) {
                System.out.println("No se encuentra el sonido");
            }
            mundo.cangrejoComido("la LANGOSTA");
        }
    }
    
    public int getGusanos() {
        return numOfWorms;
    }
}


