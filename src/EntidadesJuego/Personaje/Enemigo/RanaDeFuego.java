package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Observers.Observer;

public class RanaDeFuego extends Enemigo {

    public RanaDeFuego(float[] posiciones) {
        super(posiciones);
    }

    public RanaDeFuego(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
    }
    

//Metodos
    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
    }

    @Override
    public void agregarObserver(Observer obs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }

    public void convertirEnBola() {}
}