package EntidadesJuego.PowerUp;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PocionRoja extends Pocion {
    protected int incrementoFuerza;
    private static final int INCREMENTO_FUERZA_DEFAULT = 5; // Valor por defecto

    /**
     * @param posiciones Posicion [x, y]
     * @param incrementoFuerza Valor de fuerza a incrementar
     */
    public PocionRoja(float[] posiciones) {
        super(posiciones);
        
        spriteActual = fabricasprites.crearPocionRoja();
        
        ancho = spriteActual.getWidth();  
        alto = spriteActual.getHeight();
        posX -= ancho/2;          
        posY -= alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
        
        // SOLUCIÓN: Inicializar el incremento de fuerza
        this.incrementoFuerza = INCREMENTO_FUERZA_DEFAULT;
    }
    
    // Constructor alternativo si quieres especificar el incremento
    public PocionRoja(float[] posiciones, int incrementoFuerza) {
        this(posiciones);
        this.incrementoFuerza = incrementoFuerza;
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        aplicarEfecto(jugador);
    }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        System.out.println("PocionRoja aplicada - Incremento de fuerza: " + incrementoFuerza);
        SoundManager.playSound("pocion", "pocion.wav");
        jugador.aplicarPocionRoja(incrementoFuerza); 
        jugador.aumentarPuntaje(puntos); // Dar puntos por recoger la poción
        setActivo(false);    
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}