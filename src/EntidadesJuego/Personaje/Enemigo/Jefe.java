package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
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

public abstract class Jefe extends Enemigo{

    @Override
    public void atacarJugador(Jugador jugador) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        throw new UnsupportedOperationException("Not supported yet.");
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
    public void colisionarCon(Obstaculo o) {
      throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Proyectil p) {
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

    @Override
    public Sprite get_sprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
    }

    @Override
    public float get_pos_x() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_pos_x'");
    }

    public float get_pos_y(){
        return 0;
    }

}
