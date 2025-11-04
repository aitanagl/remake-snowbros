package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.ClaveSkinEntidad;
import Fabricas.Sprite;

public class PocionRoja extends Pocion {
    protected int incrementoFuerza;

    /**
     * @param posiciones Posicion [x, y]
     * @param incrementoFuerza Valor de fuerza a incrementar
     */
    public PocionRoja(float[] posiciones) {
        super(posiciones);
        this.incrementoFuerza = 2;
    }

    @Override
    protected void inicializarSprite() {
        spriteActual = fabricasprites.crearPocionRoja();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho / 2;
        posY -= alto / 2;
        hitbox = new java.awt.Rectangle((int) posX, (int) posY, ancho, alto);
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionRoja(incrementoFuerza);
        jugador.recogerPowerUp(150);
    }
    

    @Override
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.crearPocionRoja();
        setSpriteActual(nuevosprite);
    }

    public int getIncrementoFuerza() {
        return incrementoFuerza;
    }

    public void setIncrementoFuerza(int incrementoFuerza) {
        this.incrementoFuerza = incrementoFuerza;
    }
}