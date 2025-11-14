package EntidadesJuego.PowerUp;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PocionVerde extends Pocion {

    public PocionVerde(float[] posiciones) {
        super(posiciones);
        
        spriteActual = fabricasprites.crearPocionVerde();
        ancho = spriteActual.getWidth();  
        alto = spriteActual.getHeight();
        posX -= ancho/2;          
        posY -= alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        aplicarEfecto(jugador);
    }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        System.out.println("PocionVerde recogida por jugador");
        SoundManager.playSound("pocion", "pocion.wav");
        jugador.aplicarPocionVerde();
        jugador.aumentarPuntaje(puntos); // Dar puntos por recoger la poción
        setActivo(false); 
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}