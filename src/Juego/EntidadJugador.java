package src.Juego;

import src.Grafica.Observer;
import src.entidades_juego.PowerUp.PowerUp;

public interface EntidadJugador extends EntidadLogica {
    public void moverJugador(float dx, float dy);
    public PuntajeJugador getPuntaje();
    public void agregarObserver(Observer o);
    public void eliminarObserver(Observer o);
    public void notificarObserver();
    //public void recibirOrdenPorTeclado(EntradaTeclado e);
    public void recogerItem(PowerUp p);
}
