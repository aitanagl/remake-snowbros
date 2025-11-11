package EntidadesJuego.Personaje.Enemigo;

import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;

public class Moghera extends Jefe {
    private FabricaSprites fabricaSpritesManager;

    public Moghera(float[] posiciones) {
        super(posiciones);
        System.out.println("new moghera");
        fabricaSpritesManager = FabricaSpritesManager.getfabricasprites();
        spriteActual = fabricaSpritesManager.crearMoghera();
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
