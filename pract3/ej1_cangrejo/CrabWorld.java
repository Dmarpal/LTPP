import greenfoot.*; 

public class CrabWorld extends World {
    public static final int NUM_GUSANOS = 15;
    public static final int PROB_ESPECIAL = 20; 
    public static final int TIEMPO_INICIAL = 30;
    public static final int TIEMPO_EXTRA = 5; 
    
    private int tiempoRestante; 
    private long ultimoSegundo;
    private boolean terminado = false; 


    //Constructor
    public CrabWorld() {
        super(560, 560, 1); 
        prepararPartida(); 
    }

    private void prepararPartida() {
        addObject(new Crab(), getWidth() / 2, getHeight() / 2);
    
        for (int i = 0; i < NUM_GUSANOS; i++) {
            Worm gusano; 
            if (Greenfoot.getRandomNumber(100) < PROB_ESPECIAL) {
                gusano = new SpecialWorm();
            } else {
                gusano = new Worm(); 
            }
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
            addObject(gusano, x, y); 
        }
    
        tiempoRestante = TIEMPO_INICIAL; 
        ultimoSegundo = System.currentTimeMillis();
        mostrarTiempo(); 
    }

    public void started() {
        ultimoSegundo = System.currentTimeMillis(); 
    }

    public void act() {
        if (terminado) {
            return; 
        }
    
        long ahora = System.currentTimeMillis(); 
        if (ahora - ultimoSegundo >= 1000) {
            tiempoRestante--; 
            ultimoSegundo = ultimoSegundo + 1000; 
        }
        mostrarTiempo();
    
        if (getObjects(Worm.class).isEmpty()) {
            terminar("Has ganado!!! Te has comido todos los gusanos");
        }else if (tiempoRestante <= 0) {
            terminar("Se acabo el tiempo. Has perdido!!!");
        }
    }

    public void sumarTiempo(int segundos) {
        tiempoRestante = tiempoRestante + segundos;
        mostrarTiempo(); 
    }

    private void mostrarTiempo() {
        showText("Tiempo: " + tiempoRestante + " s", 70, 20); 
    }

    private void terminar(String mensaje) {
        terminado = true; 
        showText(mensaje, getWidth() / 2, getHeight() / 2); 
        Greenfoot.stop();
    }
}