package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import CapaLogica.Estados.Enemigos.EstadoEnemigoClave;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;

public class DemonioRojo extends Enemigo {

    public DemonioRojo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearDemonioRojo();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    public Sprite getSpriteActual() {
        return this.spriteActual;
    }

    public void spriteAutomatico(ClaveSkinsEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

    public void colisionarCon(EntidadJuego ent) {
        ent.colisionarCon(this);
    }

    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }


    /*@Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
    }

    @Override
    public void agregarObserver(Observer obs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }*/

    @Override
    public void colisionarCon(Proyectil proyectil) {
       System.out.println("DEBUG: DemonioRojo colisionó con proyectil");
        proyectil.impactarEnemigo(this);
    }
}
  

