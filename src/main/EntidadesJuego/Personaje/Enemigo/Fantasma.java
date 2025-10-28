package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Estados.EstadoEntidad;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;
import Interfaces.EntidadLogica;

public class Fantasma extends Enemigo {
    protected Sprite spriteActual;

    public Fantasma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearFantasma();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }

    public Fantasma(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

//Metodos
    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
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

    public void convertirEnBola() {}

    @Override
    public void colisionarCon(EntidadLogica j) {
        j.colisionarCon(this);
    }
    
}