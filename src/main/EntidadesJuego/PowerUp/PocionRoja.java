package EntidadesJuego.PowerUp;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PocionRoja extends Pocion {
    protected int incrementoFuerza;

    public PocionRoja(float[] posiciones) {
        super(posiciones);
        
        spriteActual = fabricasprites.crearPocionRoja();
        
        ancho=spriteActual.getWidth();  
        alto=spriteActual.getHeight();
        posX-=ancho/2;          
        posY-=alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
        //this.incrementoFuerza = incrementoFuerza;
        //como lo saque del parametro, no se donde pasar ese atributo
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        SoundManager.playSound("pocion", "pocion.wav");
        jugador.aplicarPocionRoja(incrementoFuerza); 
        setActivo(false);    
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}
