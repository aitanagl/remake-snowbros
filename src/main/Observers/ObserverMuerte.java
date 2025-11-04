package Observers;
import EntidadesJuego.Personaje.Jugador;

public interface ObserverMuerte extends Observer{
    public void muereJugador(Jugador jugador);
}
