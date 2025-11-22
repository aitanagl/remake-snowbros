package EntidadesJuego.PowerUp;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class Vida extends PowerUp {
    
    public Vida(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearVida();
        ancho=spriteActual.getWidth();  
        alto=spriteActual.getHeight();
        posX-=ancho/2;          
        posY-=alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        SoundManager.playSound(this.toString(), "pocion.wav");
        if (!isActivo()) return;

        jugador.ganarUnaVida();
        setActivo(false);
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}
