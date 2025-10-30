package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;

public class TrollAmarillo extends Enemigo {
    protected Sprite spriteActual;

    public TrollAmarillo(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearTrollAmarillo();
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
        Sprite nuevosprite = fabricasprites.roperoTrollAmarillo(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

//Metodos
    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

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
    }
        */

    public void convertirEnBola() {}

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

}