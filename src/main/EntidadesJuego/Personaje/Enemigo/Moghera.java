package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;

public class Moghera extends Jefe {

    public Moghera(float[] posiciones) {
        System.out.println("new moghera");
        super(posiciones);
        spriteActual = fabricasprites.crearMoghera();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoMoghera(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
}
