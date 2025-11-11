package EntidadesJuego.Personaje.Enemigo;

import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;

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

    public void actualizar(){
        if(contadorNieve >= resistencia && claveSkinActual != ClaveSkinEntidad.CONGELADO){
            System.out.println("Moghera congelado");
            contadorNieve = 0;
            claveSkinActual = ClaveSkinEntidad.CONGELADO;
            spriteActual = fabricasprites.roperoMoghera(Direccion.DERECHA, claveSkinActual);
            ancho=spriteActual.getWidth();
            alto=spriteActual.getHeight();
            posX-=ancho/2;
            posY-=alto/2;
            hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        }
        if(contadorNieve >= resistenciaFase2 && claveSkinActual == ClaveSkinEntidad.CONGELADO){
            timeOut ++;

            System.out.println("Moghera empujado");
            claveSkinActual = ClaveSkinEntidad.MURIENDO;
            spriteActual = fabricasprites.roperoMoghera(Direccion.DERECHA, claveSkinActual);
            ancho=spriteActual.getWidth();
            alto=spriteActual.getHeight();
            posX-=ancho/2;
            posY-=alto/2;
            hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);

            if(timeOut < tiempoMuerte){
                desaparecer();
            }
        }
    }
}
