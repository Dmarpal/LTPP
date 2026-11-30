import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Hereda de worm y es mas grande, tiene posibilidad de rotar del 25%
 */

public class SpecialWorm extends Worm {
    
    public SpecialWorm() {
        super(); 
        GreenfootImage imagen = new GreenfootImage("Worm.png");
        imagen.scale(imagen.getWidth()*2, imagen.getHeight()*2);
        setImage(imagen); 
    }
    
    @Override
    public void act() {
        super.act();
        if (Greenfoot.getRandomNumber(100) < 25) {
            turn(15);
        }
    }
}