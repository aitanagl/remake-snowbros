package Interfaces;

import EntidadesJuego.PowerUp.PowerUp;
import Observers.Observer;
public interface EntidadJugador extends EntidadLogica {
    public void moverJugador(float dx, float dy);
    public int getPuntaje();
    public void agregarObserver(Observer o);
    public void eliminarObserver(Observer o);
    public void notificarObserver();
    public void recogerPowerUp(PowerUp p);
}
