package EntidadesJuego.PowerUp;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PocionAzul extends Pocion {
    protected Sprite spriteActual;
    protected float incrementoVelocidad;

    public PocionAzul(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPocionAzul();
        ancho=spriteActual.getWidth();  
        alto=spriteActual.getHeight();
        posX-=ancho/2;          
        posY-=alto/2;
        hitbox = new java.awt.Rectangle((int)posX, (int)posY, ancho, alto);
        incrementoVelocidad = 2.0f;
        //this.incrementoVelocidad = incrementoVelocidad;
        //como lo saque del parametro, no se donde pasar ese atributo incrementovelocidad..
    }

    @Override

    public void visitarJugador(Jugador jugador) {
        jugador.aplicarPocionAzul(incrementoVelocidad);    
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }

     public void spriteAutomatico(ClaveSkinsEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

}
