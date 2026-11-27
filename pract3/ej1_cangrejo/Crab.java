import greenfoot.*;

//El cangrejo lo controla el jugador con las flechas y se come los gusanos

public class Crab extends Actor{
    private int numOfWorms = 0; //Gusanos comidos
    
    public void act() {
        getWorld().showText(null, getX(), getY()); //Borra el contador de la pos anterior
        
        move(4); 
        if (Greenfoot.isKeyDown("left")) {
            turn(-3); 
        }
        if (Greenfoot.isKeyDown("right")) {
            turn(3); 
        }
        
        comerGusano(); 
        
        getWorld().showText("" + numOfWorms, getX(), getY()); //Contador encima del cangrejo
    }
    
    /**
     * Si hay un gusano en la posicion del cangrejo, se lo come. 
     * Si es especial, suma tiempo a la partida
     */
    
    private void comerGusano() {
        Worm worm = (Worm) getOneObjectAtOffset(0, 0, Worm.class);
        if (worm != null) {
            numOfWorms++;
            CrabWorld mundo = (CrabWorld) getWorld(); 
            mundo.sumarTiempo(worm.getTiempoExtra()); 
            mundo.removeObject(worm); 
            Greenfoot.playSound("eating.wav"); 
        }
    }
}