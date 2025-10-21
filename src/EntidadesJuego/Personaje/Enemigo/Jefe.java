package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import EntidadesJuego.Estructura.Obstaculo;
import Observers.Observer;

/*    public Kamakichi/moghera(float x, float y, int vidaMaxima, float velocidad, EstadoEnemigo estado, int puntosCongelar, int umbral, int puntosMuerte, Direccion direccion){
        this.posX = x;
        this.posY = y;
        //this.vida = vida;
        this.velocidadMovimiento = velocidad;
        this.estado = estado;
        this.puntosAlEliminar = puntosMuerte;
        this.puntosAlCongelar = puntosCongelar;
        this.umbral = umbral;
        this.cantidadNieveActual = 0;
        //this.direccionActual = direccion;
    }
 */

public abstract class Jefe extends Enemigo {

    public Jefe(float[] posiciones) {
        super(posiciones);
    }

    public Jefe(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
    }


    @Override
    public void notificarObservers() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Jugador j) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Enemigo e) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(PowerUp p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Plataforma p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Proyectil p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void colisionarCon(Obstaculo o) {
      throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void actualizar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void agregarObserver(Observer obs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }
}
