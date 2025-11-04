package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.ClaveSkinEntidad;
import Fabricas.Sprite;

public class PocionAzul extends Pocion {
    protected float incrementoVelocidad;

    /**
     * @param posiciones Posicion [x, y]
     * @param incrementoVelocidad Valor de velocidad a incrementar
     */
    public PocionAzul(float[] posiciones) {
        super(posiciones);
        this.incrementoVelocidad = 2.0f;
    }

    @Override
    protected void inicializarSprite() {
        spriteActual = fabricasprites.crearPocionAzul();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho / 2;
        posY -= alto / 2;
        hitbox = new java.awt.Rectangle((int) posX, (int) posY, ancho, alto);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionAzul(incrementoVelocidad);
        jugador.recogerPowerUp(150); // ✅ SUMA 150 PUNTOS
    }

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.crearPocionAzul();
        setSpriteActual(nuevosprite);
    }

    public float getIncrementoVelocidad() {
        return incrementoVelocidad;
    }

    public void setIncrementoVelocidad(float incrementoVelocidad) {
        this.incrementoVelocidad = incrementoVelocidad;
    }
}