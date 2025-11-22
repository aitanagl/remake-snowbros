package EntidadesJuego.PowerUp;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Helpers.PowerUpManager;

public class PocionVerde extends Pocion {
    protected PowerUpManager manager;
    public PocionVerde(float[] posiciones) {
        super(posiciones);
        
        spriteActual = fabricasprites.crearPocionVerde();
        ancho = spriteActual.getWidth();  
        alto = spriteActual.getHeight();
        posX -= ancho/2;          
        posY -= alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
        manager=PowerUpManager.getPWUPManagerInstance();
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        aplicarEfecto(jugador);
    }

    @Override
    public void aplicarEfecto(Jugador jugador) {
        System.out.println("PocionVerde recogida por jugador");
        SoundManager.playSound(this.toString(), "pocion.wav");
        manager.aplicarPocionVerde();
        jugador.aumentarPuntaje(puntos);
        setActivo(false); 
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
}