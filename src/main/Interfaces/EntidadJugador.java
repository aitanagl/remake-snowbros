package Interfaces;

import CapaDatos.MapeoPosiciones;
import EntidadesJuego.PowerUp.PowerUp;
import Observers.ObserverGrafico;
public interface EntidadJugador extends EntidadLogica {
    //public void moverJugador(float dx, float dy, MapeoPosiciones mapa);
    public int getPuntaje();
    //public void agregarObserver(Observer o);
    //public void eliminarObserver(Observer o);
    //public void notificarObserver();
    public void recogerPowerUp(PowerUp p);
    public void agregarObserverGrafico(ObserverGrafico o);
    public void eliminarObserverGrafico(ObserverGrafico o);
    public void notificarObserverGrafico();
}
