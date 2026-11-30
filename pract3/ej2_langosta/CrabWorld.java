import greenfoot.*;

/**
 * Mundo del cangrejo
 * 
 * Competicion entre el cangrejo (jugador) y la langosta por comer gusanos. 
 * Hay una ballena que se los quiere comer a ambos 
 * 
 * La partida acaba si...
 * 1. No quedan gusanos, gana quien haya comido mas. 
 * 2. La langosta se come al cangrejo, gana la langosta
 * 3. La ballena se come a ambos, gana la ballena. 
 */

public class CrabWorld extends World {
    public static final int NUM_GUSANOS = 20;
    public static final int PROB_ESPECIAL = 20;
    
    private Crab cangrejo;
    private Lobster langosta;
    private Whale ballena;
    private boolean terminado = false;
    
    //Constructor
    
    public CrabWorld() {
        super(560, 560, 1);
        prepararPartida();
    }
    
    //Crea los 3 jugadores y reparte los gusanos
    
    private void prepararPartida() {
        cangrejo = new Crab();
        langosta = new Lobster();
        ballena = new Whale();
        addObject(cangrejo, getWidth()/2, getHeight()/2); //En el centro
        addObject(langosta, 60, 60);                      //Esquina sup. izq.
        addObject(ballena, getWidth()-80, getHeight()-80);//Esquina inf. der.
        
        for (int i = 0; i < NUM_GUSANOS; i++) {
            Worm gusano;
            if (Greenfoot.getRandomNumber(100) < PROB_ESPECIAL) {
                gusano = new SpecialWorm();
            }else {
                gusano = new Worm();
            }
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight()-40);
            addObject(gusano, x, y);
        }
        mostrarMarcador();
    }
    
    public void act() {
        if (terminado) {
            return;
        }
        mostrarMarcador();
        
        if (getObjects(Worm.class).isEmpty()) {
            int c = cangrejo.getGusanos();
            int l = langosta.getGusanos();
            if (l < c) {
                terminar("No quedan mas gusanos, gana el CANGREJO!! " + c + "a " + l);
            }else if (c < l) {
                terminar("No quedan mas gusanos, gana la LANGOSTA!! " + l + "a " + c);
            }else {
                terminar("No quedan mas gusanos, EMPATE a " + c + " !!");
            }
        }
    }
    
    public void cangrejoComido(String ganador) {
        terminar(ganador + " se ha comido al cangrejo!! Gana " + ganador);
    }
    
    private void mostrarMarcador() {
        showText("Cangrejo: "+ cangrejo.getGusanos()
                 + "    Langosta: " + langosta.getGusanos()
                 + "    Ballena: " + ballena.getGusanos(),
                 getWidth()/2, 15);
    }
    
    private void terminar(String mensaje) {
        if (!terminado) {
            terminado = true;
            mostrarMarcador();
            showText(mensaje, getWidth()/2, getHeight()/2);
            Greenfoot.stop();
        }
    }
}