package EntidadesJuego.PowerUp;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PocionAzul extends Pocion {
    protected Sprite spriteActual;
    protected static final float incrementoVelocidad = 2.0f;

    public PocionAzul(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPocionAzul();
        ancho=spriteActual.getWidth();  
        alto=spriteActual.getHeight();
        posX-=ancho/2;          
        posY-=alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
        //this.incrementoVelocidad = incrementoVelocidad;
        //como lo saque del parametro, no se donde pasar ese atributo incrementovelocidad..
    }

    @Override

    public void visitarJugador(Jugador jugador) {
        SoundManager.playSound("pocion", "pocion.wav");
        jugador.aplicarPocionAzul(incrementoVelocidad);
        setActivo(false); 
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}
