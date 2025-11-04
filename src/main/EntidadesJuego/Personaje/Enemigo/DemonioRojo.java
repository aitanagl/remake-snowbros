package EntidadesJuego.Personaje.Enemigo;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionNormal;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoNormal;
import Fabricas.Sprite;

public class DemonioRojo extends Enemigo {

    public DemonioRojo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearDemonioRojo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        velocidadMovimiento=0.5f; //se mueven lento
        comportamientoColision=new ColisionNormal();
        comportamientoMovimiento=new MovimientoNormal();
    }

    public Sprite getSpriteActual() {
        return this.spriteActual;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    

}
  

