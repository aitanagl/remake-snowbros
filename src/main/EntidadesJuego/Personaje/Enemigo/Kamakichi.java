package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import java.awt.Rectangle;

public class Kamakichi extends Jefe {
    protected Sprite spriteActual;

    public Kamakichi(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearKamakichi();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }

    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

    public void spriteAutomatico(ClaveSkinsEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

    @Override
    public void convertirEnBola() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'convertirEnBola'");
    }

    @Override
    public void colisionarCon(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    
   
    
}
