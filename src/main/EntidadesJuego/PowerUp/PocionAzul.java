package EntidadesJuego.PowerUp;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PocionAzul extends Pocion {
    protected static final float incrementoVelocidad = 5f;

    public PocionAzul(float[] posiciones) {
        super(posiciones);
        tiempoEfecto = 5;
        spriteActual = fabricasprites.crearPocionAzul();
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
        System.out.println("PocionAzul recogida por jugador");
        SoundManager.playSound(this.toString(), "pocion.wav");
        jugador.aplicarPocionAzul(incrementoVelocidad, tiempoEfecto);
        jugador.aumentarPuntaje(puntos);
        setActivo(false);
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}