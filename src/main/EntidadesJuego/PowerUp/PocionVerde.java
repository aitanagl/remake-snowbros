package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.ClaveSkinEntidad;
import Fabricas.Sprite;

public class PocionVerde extends Pocion { // 15 segundos

    public PocionVerde(float[] posiciones) {
        super(posiciones);
    }

    @Override
    protected void inicializarSprite() {
        spriteActual = fabricasprites.crearPocionVerde();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho / 2;
        posY -= alto / 2;
        hitbox = new java.awt.Rectangle((int) posX, (int) posY, ancho, alto);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionVerde();
        jugador.recogerPowerUp(150);
    }

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.crearPocionVerde();
        setSpriteActual(nuevosprite);
    }
}