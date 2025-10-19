package Juego;

import EntidadesJuego.PowerUp.PowerUp;
import Grafica.Observer;

public interface EntidadJugador extends EntidadLogica {
    public void moverJugador(float dx, float dy);
    public int getPuntaje();
    public void agregarObserver(Observer o);
    public void eliminarObserver(Observer o);
    public void notificarObserver();
    public void recogerItem(PowerUp p);
}
