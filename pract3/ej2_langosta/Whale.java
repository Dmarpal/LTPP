import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * La ballena se mueve al azar intentando comerse a la langosta y al cangrejo.
 * Si se come un gusano o la langosta, va aumentando el tamaño
 * Imagen dibujada con codigo
 */
public class Whale extends Actor {
    private static final int TAM_MAXIMO = 200;
    private int ancho = 70;
    private int numOfWorms = 0;
    
    public Whale() {
        dibujar();
    }
    
    public void act() {
        moverAlAzar();
        comerGusano();
        comerLangosta();
        comerCangrejo();
    }
    
    //Mismo mov que la langosta, pero ms lento
    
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
        Worm worm = (Worm) getOneIntersectingObject(Worm.class);
        if (worm != null) {
            numOfWorms++;
            getWorld().removeObject(worm);
            Greenfoot.playSound("eating.wav");
            crecer();
        }
    }
    
    private void comerLangosta() {
        Lobster lobster = (Lobster) getOneIntersectingObject(Lobster.class);
        if (lobster != null) {
            getWorld().removeObject(lobster);
            crecer(); 
        }
    }
    
    private void comerCangrejo() {
        Crab crab = (Crab) getOneIntersectingObject(Crab.class);
        if (crab != null) {
            CrabWorld mundo = (CrabWorld) getWorld();
            mundo.removeObject(crab);
            mundo.cangrejoComido("la BALLENA");
        }
    }
    
    //Aumentar tamaño ballena
    
    private void crecer() {
        if(ancho < TAM_MAXIMO) {
            ancho = ancho + 10;
            dibujar();
        }
    }
    
    private void dibujar() {
        int alto = ancho / 2;
        GreenfootImage imagen = new GreenfootImage(ancho, alto);
        imagen.fillOval(0, 0, ancho*3/4, alto); //Cuerpo
        int[] colaX = {ancho*2/3, ancho-1, ancho-1};
        int[] colaY = {alto/2, 0, alto-1};
        imagen.fillPolygon(colaX, colaY, 3); //Cola
        imagen.setColor(Color.WHITE);
        imagen.fillOval(ancho/8, alto/4, alto/5+2, alto/5+2); //Ojos
        setImage(imagen);
    }
    
    public int getGusanos() {
        return numOfWorms;
    }
}
