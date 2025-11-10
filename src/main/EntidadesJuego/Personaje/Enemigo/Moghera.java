package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Fabricas.Sprite;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Estados.Enemigos.EstadoCongeladoEnemigo;

public class Moghera extends Jefe {
    private FabricaSprites fabricaSpritesManager;

    public Moghera(float[] posiciones) {
        super(posiciones);
        fabricaSpritesManager = FabricaSpritesManager.getfabricasprites();
        spriteActual = fabricaSpritesManager.crearMoghera();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    @Override
    public void colisionarCon(Proyectil p) {
        this.colisionarCon(p);
    }

    public void colisionarCon(BolaDeNieve b){
        contadorNieve++;
        if(contadorNieve >= resistencia){
            this.cambiarEstado(new EstadoCongeladoEnemigo(contadorNieve));
        }
    }
   

  
}
