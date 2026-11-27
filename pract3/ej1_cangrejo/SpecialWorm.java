import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class SpecialWorm extends Worm {
    
    public SpecialWorm() {
        super(); 
        GreenfootImage imagen = new GreenfootImage("Worm.png");
        imagen.scale(imagen.getWidth()*2, imagen.getHeight()*2);
        setImage(imagen); 
    }
    
    @Override
    public int getTiempoExtra(){
        return CrabWorld.TIEMPO_EXTRA;
    }
}