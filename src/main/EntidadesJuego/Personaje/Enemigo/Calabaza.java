package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;
import Interfaces.EntidadLogica;

public class Calabaza extends Enemigo {

    public Calabaza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearCalabaza();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }

    public Calabaza(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
    }
    
    
    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoDemonioRojo(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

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
    }
*/
    

    @Override
    public void colisionarCon(EntidadLogica j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void convertirEnBola() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'convertirEnBola'");
    }
}