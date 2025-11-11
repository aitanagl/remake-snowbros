package EntidadesJuego.Personaje.Enemigo;

import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Estados.Enemigos.EstadoJefeEnemigo;

public class Kamakichi extends Jefe {
    protected Sprite spriteActual;

    public Kamakichi(float[] posiciones) {
        super(posiciones);
        System.out.println("new kamakichi");
        this.estado=new EstadoJefeEnemigo();
        spriteActual = fabricasprites.crearKamakichi();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoKamakichi(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

}
